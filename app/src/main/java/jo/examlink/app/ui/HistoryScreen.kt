package jo.examlink.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.OpenInBrowser
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import jo.examlink.app.data.ExamHistoryEntry
import jo.examlink.app.theme.LocalExamColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private enum class HistoryFilter(val labelAr: String) {
    ALL("الكل"),
    MINISTERIAL("وزارية - الأردن"),
    GENERAL("عامة")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HistoryScreen(
    history: List<ExamHistoryEntry>,
    onCopyUrl: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
    onShareUrl: (String, String) -> Unit,
    onDeleteItem: (String) -> Unit,
    onClearAll: () -> Unit,
    onGoToCreate: () -> Unit
) {
    val c = LocalExamColors.current
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf(HistoryFilter.ALL) }
    var showClearDialog by remember { mutableStateOf(false) }
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }

    val filtered = remember(history, query, filter) {
        history.filter { entry ->
            val matchesFilter = when (filter) {
                HistoryFilter.ALL -> true
                HistoryFilter.MINISTERIAL -> entry.isJordanMinisterial
                HistoryFilter.GENERAL -> !entry.isJordanMinisterial
            }
            val q = query.trim()
            val matchesQuery = q.isEmpty() ||
                entry.title.contains(q, ignoreCase = true) ||
                entry.subject.contains(q, ignoreCase = true) ||
                entry.sessionLabel.contains(q, ignoreCase = true)
            matchesFilter && matchesQuery
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            containerColor = c.surface,
            titleContentColor = c.textPrimary,
            textContentColor = c.textSecondary,
            title = { Text("مسح السجل بالكامل؟", style = MaterialTheme.typography.titleMedium) },
            text = { Text("سيتم حذف جميع الروابط المحفوظة من التطبيق فقط، وتبقى النماذج موجودة في حساب Google الخاص بك.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearAll()
                        showClearDialog = false
                    }
                ) {
                    Text("مسح الكل", color = c.textPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("إلغاء", color = c.textSecondary)
                }
            }
        )
    }

    if (pendingDeleteId != null) {
        val targetId = pendingDeleteId!!
        AlertDialog(
            onDismissRequest = { pendingDeleteId = null },
            containerColor = c.surface,
            titleContentColor = c.textPrimary,
            textContentColor = c.textSecondary,
            title = { Text("حذف هذا الرابط؟", style = MaterialTheme.typography.titleMedium) },
            text = { Text("سيتم إزالة الامتحان من سجل التطبيق فقط.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteItem(targetId)
                        pendingDeleteId = null
                    }
                ) {
                    Text("حذف", color = c.textPrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteId = null }) {
                    Text("إلغاء", color = c.textSecondary)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        if (history.isNotEmpty()) {
            FlatTextField(
                value = query,
                onValueChange = { query = it },
                label = "بحث في السجل",
                placeholder = "اسم المادة أو الدورة...",
                trailingIcon = if (query.isNotEmpty()) {
                    {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Outlined.Close, contentDescription = "مسح البحث", tint = c.textSecondary)
                        }
                    }
                } else null
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HistoryFilter.entries.forEach { f ->
                    FlatSelectableChip(
                        text = f.labelAr,
                        selected = filter == f,
                        onClick = { filter = f }
                    )
                }
                Spacer(Modifier.weight(1f))
                TextButton(onClick = { showClearDialog = true }) {
                    Text("مسح الكل", style = MaterialTheme.typography.labelMedium, color = c.textSecondary)
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = "عدد الروابط المعروضة: ${filtered.size} من ${history.size}",
                style = MaterialTheme.typography.bodySmall,
                color = c.textMuted
            )
            Spacer(Modifier.height(10.dp))
        }

        if (filtered.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                FlatCard(modifier = Modifier.padding(horizontal = 8.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.History,
                            contentDescription = null,
                            tint = c.textSecondary,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (history.isEmpty()) "لا توجد امتحانات محفوظة بعد" else "لا توجد نتائج مطابقة للبحث",
                            style = MaterialTheme.typography.titleMedium,
                            color = c.textPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (history.isEmpty()) {
                                "كل رابط امتحان تنشئه سيُحفظ هنا تلقائياً لسهولة النسخ والفتح في أي وقت."
                            } else {
                                "جرّب كلمة بحث أخرى أو اختر «الكل»."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = c.textSecondary
                        )
                        if (history.isEmpty()) {
                            Spacer(Modifier.height(14.dp))
                            FlatPrimaryButton(
                                text = "إنشاء أول امتحان",
                                onClick = onGoToCreate,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.id }) { entry ->
                    FlatCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = entry.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = c.textPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = formatArabicDate(entry.createdAtMillis),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = c.textMuted
                                )
                            }
                            IconButton(
                                onClick = { pendingDeleteId = entry.id },
                                modifier = Modifier.size(34.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteOutline,
                                    contentDescription = "حذف",
                                    tint = c.textSecondary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (entry.isJordanMinisterial) {
                                FlatMetaBadge("وزارية - الأردن", solid = true)
                                if (entry.sessionLabel.isNotBlank()) {
                                    FlatMetaBadge(entry.sessionLabel)
                                }
                            } else {
                                FlatMetaBadge("امتحان عام")
                            }
                            if (entry.difficultyLabel.isNotBlank()) {
                                FlatMetaBadge(entry.difficultyLabel)
                            }
                            FlatMetaBadge("${entry.questionCount} سؤال · ${entry.pageCount} صفحات")
                        }

                        Spacer(Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(c.background)
                                .border(1.dp, c.border, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = entry.formUrl,
                                style = MaterialTheme.typography.bodySmall,
                                color = c.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FlatPrimaryButton(
                                text = "فتح",
                                icon = Icons.Outlined.OpenInBrowser,
                                onClick = { onOpenUrl(entry.formUrl) },
                                modifier = Modifier.weight(1f).height(42.dp)
                            )
                            FlatOutlineButton(
                                text = "نسخ",
                                icon = Icons.Outlined.ContentCopy,
                                onClick = { onCopyUrl(entry.formUrl) },
                                modifier = Modifier.weight(1f).height(42.dp)
                            )
                            FlatOutlineButton(
                                text = "مشاركة",
                                icon = Icons.Outlined.Share,
                                onClick = { onShareUrl(entry.title, entry.formUrl) },
                                modifier = Modifier.width(108.dp).height(42.dp)
                            )
                        }
                    }
                }
                item { Spacer(Modifier.height(8.dp)) }
            }
        }
    }
}

private fun formatArabicDate(millis: Long): String {
    if (millis <= 0L) return ""
    val fmt = SimpleDateFormat("yyyy/MM/dd · HH:mm", Locale.US)
    return fmt.format(Date(millis))
}
