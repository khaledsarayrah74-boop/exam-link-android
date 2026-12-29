package jo.examlink.app.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.NoteAdd
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import jo.examlink.app.data.CreatedFormResult
import jo.examlink.app.data.Difficulty
import jo.examlink.app.data.ExamConfig
import jo.examlink.app.data.ExamGenerator
import jo.examlink.app.data.MinisterialSession
import jo.examlink.app.data.QuestionSource
import jo.examlink.app.data.SavedSummary
import jo.examlink.app.theme.LocalExamColors
import kotlin.math.ceil

@Composable
fun CreateScreen(
    config: ExamConfig,
    onConfigChange: (ExamConfig) -> Unit,
    isScriptConfigured: Boolean,
    savedSummaries: List<SavedSummary>,
    isGenerating: Boolean,
    errorMessage: String?,
    lastResult: CreatedFormResult?,
    lastNotices: List<String>,
    onGenerateClick: () -> Unit,
    onOpenBridgeSetup: () -> Unit,
    onSaveSummary: (String, String) -> Unit,
    onCopyUrl: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
    onShareUrl: (String, String) -> Unit
) {
    val c = LocalExamColors.current
    val scrollState = rememberScrollState()
    androidx.compose.runtime.LaunchedEffect(lastResult?.formUrl) {
        if (lastResult != null) {
            scrollState.animateScrollTo(0)
        }
    }
    val matchedBank = remember(config.subject) { ExamGenerator.findMatchingBank(config.subject) }
    val safePages = config.pageCount.coerceAtMost(config.questionCount)
    val approxPerPage = ceil(config.questionCount.toDouble() / safePages.toDouble()).toInt()
    val totalPoints = config.questionCount * config.pointsPerQuestion

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (!isScriptConfigured) {
            FlatNoticeBanner(
                message = "لإنشاء روابط Google Forms حقيقية مجاناً، اربط سكربت Google Apps Script مرة واحدة فقط.",
                isError = false,
                actionLabel = "فتح تعليمات ربط السكربت",
                onAction = onOpenBridgeSetup
            )
        }

        // Latest created exam card at top so copy/open is effortless
        if (lastResult != null) {
            ExamResultCard(
                result = lastResult,
                notices = lastNotices,
                onCopy = { onCopyUrl(lastResult.formUrl) },
                onOpen = { onOpenUrl(lastResult.formUrl) },
                onShare = { onShareUrl(lastResult.title, lastResult.formUrl) },
                onOpenEdit = if (lastResult.editUrl.isNotBlank()) {
                    { onOpenUrl(lastResult.editUrl) }
                } else {
                    null
                }
            )
        }

        // Card 1: Subject & quick suggestions
        FlatCard {
            Text(
                text = "المادة الدراسية",
                style = MaterialTheme.typography.titleMedium,
                color = c.textPrimary
            )
            Spacer(Modifier.height(10.dp))
            FlatTextField(
                value = config.subject,
                onValueChange = { onConfigChange(config.copy(subject = it)) },
                label = "اسم المادة",
                placeholder = "مثال: تاريخ الأردن، الرياضيات، الفيزياء..."
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ExamGenerator.quickSubjectNames.forEach { name ->
                    FlatSelectableChip(
                        text = name,
                        selected = config.subject.trim() == name,
                        onClick = { onConfigChange(config.copy(subject = name)) }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            val statusText = when {
                config.subject.isBlank() -> "اكتب اسم المادة أو اخترها من القائمة أعلاه."
                matchedBank != null -> "بنك داخلي متوفر: ${matchedBank.displayName} (${matchedBank.questions.size} سؤال مصنف)."
                else -> "مادة مخصصة: أضف ملخص الدرس بالأسفل لتوليد أسئلة مخصصة منها."
            }
            Text(
                text = statusText,
                style = MaterialTheme.typography.bodySmall,
                color = c.textSecondary
            )
        }

        // Card 2: Jordan Ministerial primary option + session + difficulty
        FlatCard(strongBorder = config.isJordanMinisterial) {
            FlatSwitchRow(
                title = "امتحانات وزارية - الأردن",
                subtitle = "تضمين طابع الامتحان الوزاري والدورة المختارة في عنوان ووصف النموذج",
                checked = config.isJordanMinisterial,
                onCheckedChange = { onConfigChange(config.copy(isJordanMinisterial = it)) }
            )

            if (config.isJordanMinisterial) {
                Spacer(Modifier.height(10.dp))
                HorizontalDivider(color = c.border)
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "الدورة",
                    style = MaterialTheme.typography.labelLarge,
                    color = c.textPrimary
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MinisterialSession.entries.forEach { session ->
                        FlatSelectableChip(
                            text = session.labelAr,
                            selected = config.session == session,
                            onClick = { onConfigChange(config.copy(session = session)) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                FlatTextField(
                    value = config.customYear,
                    onValueChange = { if (it.length <= 4) onConfigChange(config.copy(customYear = it)) },
                    label = "سنة الدورة (اختياري)",
                    placeholder = "مثال: 2026"
                )
            }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = c.border)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "مستوى الصعوبة",
                style = MaterialTheme.typography.labelLarge,
                color = c.textPrimary
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Difficulty.entries.forEach { diff ->
                    FlatSelectableChip(
                        text = diff.labelAr,
                        selected = config.difficulty == diff,
                        onClick = { onConfigChange(config.copy(difficulty = diff)) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Card 3: Pages, Questions, Marks
        FlatCard {
            Text(
                text = "هيكل الامتحان",
                style = MaterialTheme.typography.titleMedium,
                color = c.textPrimary
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FlatNumberStepper(
                    label = "عدد الصفحات",
                    value = config.pageCount,
                    min = 1,
                    max = minOf(10, config.questionCount),
                    unitLabel = "صفحات في Forms",
                    onValueChange = { onConfigChange(config.copy(pageCount = it)) },
                    modifier = Modifier.weight(1f)
                )
                FlatNumberStepper(
                    label = "عدد الأسئلة",
                    value = config.questionCount,
                    min = 5,
                    max = 40,
                    unitLabel = "سؤال موضوعي",
                    onValueChange = { newCount ->
                        onConfigChange(
                            config.copy(
                                questionCount = newCount,
                                pageCount = config.pageCount.coerceAtMost(newCount)
                            )
                        )
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "اختيار سريع:",
                    style = MaterialTheme.typography.labelSmall,
                    color = c.textMuted
                )
                listOf(10, 15, 20, 30).forEach { preset ->
                    FlatSelectableChip(
                        text = "$preset",
                        selected = config.questionCount == preset,
                        onClick = {
                            onConfigChange(
                                config.copy(
                                    questionCount = preset,
                                    pageCount = config.pageCount.coerceAtMost(preset)
                                )
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FlatNumberStepper(
                    label = "العلامة لكل سؤال",
                    value = config.pointsPerQuestion,
                    min = 1,
                    max = 5,
                    unitLabel = "نقطة",
                    onValueChange = { onConfigChange(config.copy(pointsPerQuestion = it)) },
                    modifier = Modifier.weight(1f)
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "ملخص التوزيع",
                        style = MaterialTheme.typography.labelMedium,
                        color = c.textSecondary
                    )
                    Text(
                        text = "≈ $approxPerPage أسئلة/صفحة",
                        style = MaterialTheme.typography.titleSmall,
                        color = c.textPrimary
                    )
                    Text(
                        text = "المجموع: $totalPoints علامة",
                        style = MaterialTheme.typography.bodySmall,
                        color = c.textSecondary
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = c.border)
            Spacer(Modifier.height(6.dp))
            FlatSwitchRow(
                title = "حقل الاسم في بداية الامتحان",
                subtitle = "إضافة خانة اختيارية لاسم الطالب أعلى النموذج",
                checked = config.includeStudentName,
                onCheckedChange = { onConfigChange(config.copy(includeStudentName = it)) }
            )
        }

        // Card 4: Question Source & Custom Summary
        FlatCard {
            Text(
                text = "مصدر الأسئلة",
                style = MaterialTheme.typography.titleMedium,
                color = c.textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "بدون أي مفاتيح API مدفوعة — يعمل محلياً عبر البنك الداخلي أو ملخصاتك.",
                style = MaterialTheme.typography.bodySmall,
                color = c.textSecondary
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                QuestionSource.entries.forEach { src ->
                    FlatSelectableChip(
                        text = src.labelAr,
                        selected = config.source == src,
                        onClick = { onConfigChange(config.copy(source = src)) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (config.source != QuestionSource.BANK) {
                Spacer(Modifier.height(12.dp))
                if (savedSummaries.isNotEmpty()) {
                    Text(
                        text = "تحميل ملخص محفوظ:",
                        style = MaterialTheme.typography.labelMedium,
                        color = c.textSecondary
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        savedSummaries.forEach { saved ->
                            FlatSelectableChip(
                                text = saved.title,
                                selected = config.summaryText == saved.content,
                                onClick = {
                                    onConfigChange(
                                        config.copy(
                                            subject = config.subject.ifBlank { saved.subject },
                                            summaryText = saved.content
                                        )
                                    )
                                }
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }

                FlatTextField(
                    value = config.summaryText,
                    onValueChange = { onConfigChange(config.copy(summaryText = it)) },
                    label = "ملخص الدرس أو الملاحظات",
                    placeholder = "مثال: المصطلح: التعريف...\nأو جملاً تحتوي على تواريخ وأسباب ونتائج.",
                    singleLine = false,
                    minLines = 4,
                    maxLines = 8
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FlatOutlineButton(
                        text = "حفظ هذا الملخص",
                        icon = Icons.Outlined.BookmarkAdd,
                        enabled = config.summaryText.trim().length >= 20,
                        onClick = {
                            val title = config.subject.trim().ifBlank { "ملخص جديد" }
                            onSaveSummary(title, config.summaryText.trim())
                        },
                        modifier = Modifier.weight(1f)
                    )
                    if (config.summaryText.isNotEmpty()) {
                        FlatOutlineButton(
                            text = "مسح النص",
                            icon = Icons.Outlined.NoteAdd,
                            onClick = { onConfigChange(config.copy(summaryText = "")) },
                            modifier = Modifier.width(120.dp)
                        )
                    }
                }
            }
        }

        // Error Banner
        if (!errorMessage.isNullOrBlank()) {
            FlatNoticeBanner(
                message = errorMessage,
                isError = true,
                actionLabel = if (!isScriptConfigured || errorMessage.contains("السكربت") || errorMessage.contains("/exec")) {
                    "فتح تبويب الربط"
                } else null,
                onAction = if (!isScriptConfigured || errorMessage.contains("السكربت") || errorMessage.contains("/exec")) {
                    onOpenBridgeSetup
                } else null
            )
        }

        // Generate Primary CTA
        if (isGenerating) {
            FlatCard(strongBorder = true) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = c.primary,
                        strokeWidth = 2.5.dp
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "جاري توليد الأسئلة وإنشاء رابط Google Form...",
                        style = MaterialTheme.typography.titleSmall,
                        color = c.textPrimary
                    )
                }
            }
        } else {
            FlatPrimaryButton(
                text = "إنشاء رابط Google Form",
                icon = Icons.Outlined.Link,
                onClick = onGenerateClick,
                modifier = Modifier.fillMaxWidth().height(52.dp)
            )
        }

        Text(
            text = "الامتحان يُنشأ ويُصحّح مباشرة داخل Google Forms في المتصفح مع إظهار النقاط والشرح الفوري.",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Normal,
            color = c.textMuted,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Spacer(Modifier.height(10.dp))
    }
}
