package jo.examlink.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.OpenInBrowser
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import jo.examlink.app.data.SavedSummary
import jo.examlink.app.network.AppsScriptTemplate
import jo.examlink.app.theme.AppThemeMode
import jo.examlink.app.theme.LocalExamColors

@Composable
fun BridgeSetupScreen(
    scriptUrl: String,
    onSaveScriptUrl: (String) -> Unit,
    isTesting: Boolean,
    testMessage: String?,
    testIsError: Boolean,
    onTestConnection: (String) -> Unit,
    onCopyScriptCode: () -> Unit,
    onOpenAppsScriptSite: () -> Unit,
    savedSummaries: List<SavedSummary>,
    onAddSummary: (title: String, subject: String, content: String) -> Unit,
    onDeleteSummary: (String) -> Unit,
    onUseSummaryInCreate: (SavedSummary) -> Unit,
    themeMode: AppThemeMode,
    onSelectTheme: (AppThemeMode) -> Unit
) {
    val c = LocalExamColors.current
    var urlDraft by remember(scriptUrl) { mutableStateOf(scriptUrl) }
    var showCode by remember { mutableStateOf(false) }
    var showAddSummaryDialog by remember { mutableStateOf(false) }

    if (showAddSummaryDialog) {
        var sTitle by remember { mutableStateOf("") }
        var sSubject by remember { mutableStateOf("") }
        var sContent by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddSummaryDialog = false },
            containerColor = c.surface,
            titleContentColor = c.textPrimary,
            title = { Text("إضافة ملخص جديد", style = MaterialTheme.typography.titleMedium) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    FlatTextField(
                        value = sTitle,
                        onValueChange = { sTitle = it },
                        label = "عنوان الملخص",
                        placeholder = "مثال: ملخص الوحدة الأولى"
                    )
                    FlatTextField(
                        value = sSubject,
                        onValueChange = { sSubject = it },
                        label = "المادة",
                        placeholder = "مثال: تاريخ الأردن"
                    )
                    FlatTextField(
                        value = sContent,
                        onValueChange = { sContent = it },
                        label = "نص الملخص",
                        placeholder = "الصق نقاط الدرس والتعريفات والتواريخ...",
                        singleLine = false,
                        minLines = 4,
                        maxLines = 7
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = sContent.trim().length >= 16,
                    onClick = {
                        onAddSummary(
                            sTitle.trim().ifBlank { sSubject.trim().ifBlank { "ملخص بدون عنوان" } },
                            sSubject.trim(),
                            sContent.trim()
                        )
                        showAddSummaryDialog = false
                    }
                ) {
                    Text("حفظ", color = c.textPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddSummaryDialog = false }) {
                    Text("إلغاء", color = c.textSecondary)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Card 1: Connection URL & Test
        FlatCard(strongBorder = scriptUrl.isNotBlank()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "ربط Google Apps Script",
                    style = MaterialTheme.typography.titleMedium,
                    color = c.textPrimary
                )
                FlatMetaBadge(
                    text = if (scriptUrl.isNotBlank()) "محفوظ" else "غير مرتبط",
                    solid = scriptUrl.isNotBlank()
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "يعمل السكربت مجاناً على حساب Google الخاص بك لإنشاء نماذج Google Forms حقيقية دون أي مفاتيح API مدفوعة.",
                style = MaterialTheme.typography.bodySmall,
                color = c.textSecondary
            )
            Spacer(Modifier.height(12.dp))
            FlatTextField(
                value = urlDraft,
                onValueChange = { urlDraft = it },
                label = "رابط Web App (ينتهي بـ /exec)",
                placeholder = "https://script.google.com/macros/s/.../exec",
                singleLine = false,
                maxLines = 3
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlatPrimaryButton(
                    text = "حفظ الرابط",
                    icon = Icons.Outlined.Save,
                    onClick = { onSaveScriptUrl(urlDraft.trim()) },
                    modifier = Modifier.weight(1f)
                )
                FlatOutlineButton(
                    text = if (isTesting) "جاري الفحص..." else "اختبار الاتصال",
                    icon = if (isTesting) null else Icons.Outlined.Sync,
                    enabled = !isTesting,
                    onClick = { onTestConnection(urlDraft.trim()) },
                    modifier = Modifier.weight(1f)
                )
            }

            if (isTesting) {
                Spacer(Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), color = c.primary, strokeWidth = 2.dp)
                    Text("جاري التحقق من استجابة السكربت...", style = MaterialTheme.typography.bodySmall, color = c.textSecondary)
                }
            }

            if (!testMessage.isNullOrBlank()) {
                Spacer(Modifier.height(10.dp))
                FlatNoticeBanner(message = testMessage, isError = testIsError)
            }
        }

        // Card 2: Simple One-Time Setup Instructions + Copy Code
        FlatCard {
            Text(
                text = "تعليمات الربط (مرة واحدة فقط)",
                style = MaterialTheme.typography.titleMedium,
                color = c.textPrimary
            )
            Spacer(Modifier.height(10.dp))
            val steps = listOf(
                "اضغط زر «نسخ كود السكربت» بالأسفل.",
                "افتح موقع Google Apps Script واضغط «مشروع جديد» (New project).",
                "احذف الكود الافتراضي، والصق الكود المنسوخ، ثم اضغط حفظ.",
                "اضغط «نشر» (Deploy) ← «نشر جديد» (New deployment) ← اختر نوع «تطبيق ويب» (Web app).",
                "اضبط «التنفيذ بصفتي» على Me، و«من لديه حق الوصول» على Anyone (أي شخص)، ثم وافق على الصلاحية وانسخ الرابط المنتهي بـ /exec والصقه في الأعلى."
            )
            steps.forEachIndexed { idx, step ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(c.surfaceMuted)
                            .border(1.dp, c.border, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = c.textPrimary
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = step,
                        style = MaterialTheme.typography.bodyMedium,
                        color = c.textPrimary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlatPrimaryButton(
                    text = "نسخ كود السكربت",
                    icon = Icons.Outlined.ContentCopy,
                    onClick = onCopyScriptCode,
                    modifier = Modifier.weight(1f)
                )
                FlatOutlineButton(
                    text = "فتح الموقع",
                    icon = Icons.Outlined.OpenInBrowser,
                    onClick = onOpenAppsScriptSite,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(8.dp))
            FlatOutlineButton(
                text = if (showCode) "إخفاء الكود الكامل" else "عرض كود Code.gs الكامل",
                icon = Icons.Outlined.Code,
                onClick = { showCode = !showCode },
                modifier = Modifier.fillMaxWidth()
            )
            if (showCode) {
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(c.background)
                        .border(1.dp, c.border, RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = AppsScriptTemplate.CODE_GS,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        ),
                        color = c.textPrimary
                    )
                }
            }
        }

        // Card 3: Theme Switcher (3 strictly flat palettes)
        FlatCard {
            Text(
                text = "المظهر (ثلاثة ألوان فقط)",
                style = MaterialTheme.typography.titleMedium,
                color = c.textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "تبديل فوري مع حفظ الاختيار تلقائياً — بدون ألوان زاهية أو تدرجات.",
                style = MaterialTheme.typography.bodySmall,
                color = c.textSecondary
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppThemeMode.entries.forEach { mode ->
                    val selected = mode == themeMode
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onSelectTheme(mode) },
                        color = if (selected) c.surfaceMuted else c.background,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.dp,
                            color = if (selected) c.borderStrong else c.border
                        ),
                        tonalElevation = 0.dp,
                        shadowElevation = 0.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(mode.previewColor)
                                    .border(1.5.dp, c.borderStrong.copy(alpha = 0.5f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                if (selected) {
                                    Icon(
                                        imageVector = Icons.Outlined.CheckCircleOutline,
                                        contentDescription = null,
                                        tint = if (mode == AppThemeMode.WHITE) {
                                            androidx.compose.ui.graphics.Color(0xFF111111)
                                        } else {
                                            androidx.compose.ui.graphics.Color(0xFFF5F5F5)
                                        },
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = mode.labelAr,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = c.textPrimary
                            )
                        }
                    }
                }
            }
        }

        // Card 4: Saved Summaries Manager
        FlatCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "ملخصاتي المحفوظة",
                    style = MaterialTheme.typography.titleMedium,
                    color = c.textPrimary
                )
                FlatOutlineButton(
                    text = "إضافة",
                    icon = Icons.Outlined.Add,
                    onClick = { showAddSummaryDialog = true },
                    modifier = Modifier.height(38.dp)
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "احتفظ بملخصات المواد هنا لإعادة توليد امتحانات جديدة منها بسرعة.",
                style = MaterialTheme.typography.bodySmall,
                color = c.textSecondary
            )
            if (savedSummaries.isEmpty()) {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "لا توجد ملخصات محفوظة بعد.",
                    style = MaterialTheme.typography.bodySmall,
                    color = c.textMuted
                )
            } else {
                Spacer(Modifier.height(10.dp))
                savedSummaries.forEachIndexed { idx, summary ->
                    if (idx > 0) {
                        HorizontalDivider(color = c.border, modifier = Modifier.padding(vertical = 8.dp))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = summary.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = c.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (summary.subject.isNotBlank()) {
                                Text(
                                    text = summary.subject,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = c.textMuted
                                )
                            }
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = summary.content,
                                style = MaterialTheme.typography.bodySmall,
                                color = c.textSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(
                            onClick = { onDeleteSummary(summary.id) },
                            modifier = Modifier.size(34.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.DeleteOutline,
                                contentDescription = "حذف الملخص",
                                tint = c.textSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    FlatOutlineButton(
                        text = "استخدام في إنشاء امتحان",
                        onClick = { onUseSummaryInCreate(summary) },
                        modifier = Modifier.fillMaxWidth().height(38.dp)
                    )
                }
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}
