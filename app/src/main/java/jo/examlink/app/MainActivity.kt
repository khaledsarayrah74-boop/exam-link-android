package jo.examlink.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddLink
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.SettingsEthernet
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import jo.examlink.app.data.CreatedFormResult
import jo.examlink.app.data.Difficulty
import jo.examlink.app.data.ExamConfig
import jo.examlink.app.data.ExamGenerator
import jo.examlink.app.data.ExamHistoryEntry
import jo.examlink.app.data.MinisterialSession
import jo.examlink.app.data.QuestionSource
import jo.examlink.app.data.SavedSummary
import jo.examlink.app.network.AppsScriptTemplate
import jo.examlink.app.network.BridgeResult
import jo.examlink.app.network.GoogleFormsBridgeClient
import jo.examlink.app.storage.AppPreferences
import jo.examlink.app.theme.ExamLinkTheme
import jo.examlink.app.theme.LocalExamColors
import jo.examlink.app.ui.AndroidActions
import jo.examlink.app.ui.BridgeSetupScreen
import jo.examlink.app.ui.CreateScreen
import jo.examlink.app.ui.HistoryScreen
import jo.examlink.app.ui.ThemeQuickSwitcher
import kotlinx.coroutines.launch
import java.util.UUID

private enum class AppTab(val labelAr: String, val icon: ImageVector) {
    CREATE("إنشاء", Icons.Outlined.AddLink),
    HISTORY("السجل", Icons.Outlined.History),
    BRIDGE("الربط", Icons.Outlined.SettingsEthernet)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = AppPreferences(applicationContext)
        setContent {
            ExamLinkAppRoot(prefs)
        }
    }
}

@Composable
private fun ExamLinkAppRoot(prefs: AppPreferences) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var themeMode by remember { mutableStateOf(prefs.loadTheme()) }
    var currentTab by remember { mutableStateOf(AppTab.CREATE) }
    var scriptUrl by remember { mutableStateOf(prefs.loadScriptUrl()) }
    var history by remember { mutableStateOf(prefs.loadHistory()) }
    var savedSummaries by remember { mutableStateOf(prefs.loadSummaries()) }

    var examConfig by remember {
        mutableStateOf(
            ExamConfig(
                subject = "تاريخ الأردن",
                pageCount = 3,
                questionCount = 15,
                isJordanMinisterial = true,
                session = MinisterialSession.SUMMER,
                difficulty = Difficulty.MIXED,
                source = QuestionSource.BANK,
                summaryText = "",
                includeStudentName = true,
                pointsPerQuestion = 1,
                customYear = ""
            )
        )
    }

    var isGenerating by remember { mutableStateOf(false) }
    var createError by remember { mutableStateOf<String?>(null) }
    var lastResult by remember { mutableStateOf<CreatedFormResult?>(null) }
    var lastNotices by remember { mutableStateOf<List<String>>(emptyList()) }

    var isTestingBridge by remember { mutableStateOf(false) }
    var bridgeTestMessage by remember { mutableStateOf<String?>(null) }
    var bridgeTestIsError by remember { mutableStateOf(false) }

    fun showToast(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    ExamLinkTheme(mode = themeMode) {
        val c = LocalExamColors.current

        Scaffold(
            containerColor = c.background,
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(10.dp),
                        containerColor = c.primary,
                        contentColor = c.onPrimary
                    ) {
                        Text(
                            text = data.visuals.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = c.onPrimary
                        )
                    }
                }
            },
            topBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(c.background)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "رابط الامتحان",
                                style = MaterialTheme.typography.headlineMedium,
                                color = c.textPrimary
                            )
                            Text(
                                text = "Google Forms · تصحيح فوري",
                                style = MaterialTheme.typography.labelSmall,
                                color = c.textMuted
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        ThemeQuickSwitcher(
                            current = themeMode,
                            onSelect = { newMode ->
                                themeMode = newMode
                                prefs.saveTheme(newMode)
                            }
                        )
                    }
                    HorizontalDivider(color = c.border)
                }
            },
            bottomBar = {
                Surface(
                    color = c.surface,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp
                ) {
                    Column {
                        HorizontalDivider(color = c.border)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = tab == currentTab
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (selected) c.primary else Color.Transparent)
                                        .border(
                                            width = if (selected) 1.dp else 0.dp,
                                            color = if (selected) c.primary else Color.Transparent,
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .clickable { currentTab = tab }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            imageVector = tab.icon,
                                            contentDescription = tab.labelAr,
                                            tint = if (selected) c.onPrimary else c.textSecondary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = if (tab == AppTab.HISTORY && history.isNotEmpty()) {
                                                "${tab.labelAr} (${history.size})"
                                            } else {
                                                tab.labelAr
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (selected) c.onPrimary else c.textSecondary,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
                    when (tab) {
                        AppTab.CREATE -> CreateScreen(
                            config = examConfig,
                            onConfigChange = {
                                examConfig = it
                                createError = null
                            },
                            isScriptConfigured = scriptUrl.isNotBlank(),
                            savedSummaries = savedSummaries,
                            isGenerating = isGenerating,
                            errorMessage = createError,
                            lastResult = lastResult,
                            lastNotices = lastNotices,
                            onGenerateClick = {
                                val cleanSubject = examConfig.subject.trim()
                                if (cleanSubject.isEmpty()) {
                                    createError = "اكتب اسم المادة أولاً أو اختر مادة من القائمة السريعة."
                                    return@CreateScreen
                                }
                                if (examConfig.questionCount < 5 || examConfig.questionCount > 40) {
                                    createError = "يجب أن يكون عدد الأسئلة بين 5 و 40 سؤالاً."
                                    return@CreateScreen
                                }
                                val urlError = GoogleFormsBridgeClient.validateScriptUrl(scriptUrl)
                                if (urlError != null) {
                                    createError = urlError
                                    return@CreateScreen
                                }

                                createError = null
                                isGenerating = true
                                scope.launch {
                                    val generated = ExamGenerator.generateExam(examConfig)
                                    when (val res = GoogleFormsBridgeClient.createGoogleForm(scriptUrl, generated)) {
                                        is BridgeResult.Success -> {
                                            lastResult = res.data
                                            lastNotices = generated.notices
                                            val newEntry = ExamHistoryEntry(
                                                id = UUID.randomUUID().toString(),
                                                title = res.data.title,
                                                subject = generated.subject,
                                                formUrl = res.data.formUrl,
                                                editUrl = res.data.editUrl,
                                                isJordanMinisterial = generated.isJordanMinisterial,
                                                sessionLabel = if (generated.isJordanMinisterial) {
                                                    generated.session.labelAr
                                                } else {
                                                    ""
                                                },
                                                difficultyLabel = generated.difficulty.labelAr,
                                                questionCount = res.data.questionCount,
                                                pageCount = res.data.pageCount,
                                                totalPoints = res.data.totalPoints,
                                                createdAtMillis = System.currentTimeMillis(),
                                                sourceLabel = examConfig.source.labelAr
                                            )
                                            val updated = listOf(newEntry) + history
                                            history = updated
                                            prefs.saveHistory(updated)
                                            showToast("تم إنشاء رابط Google Form وحفظه في السجل")
                                        }
                                        is BridgeResult.Failure -> {
                                            createError = res.messageAr
                                        }
                                    }
                                    isGenerating = false
                                }
                            },
                            onOpenBridgeSetup = { currentTab = AppTab.BRIDGE },
                            onSaveSummary = { title, content ->
                                val item = SavedSummary(
                                    id = UUID.randomUUID().toString(),
                                    title = title,
                                    subject = examConfig.subject.trim(),
                                    content = content,
                                    updatedAtMillis = System.currentTimeMillis()
                                )
                                val updated = listOf(item) + savedSummaries
                                savedSummaries = updated
                                prefs.saveSummaries(updated)
                                showToast("تم حفظ الملخص بنجاح")
                            },
                            onCopyUrl = { url ->
                                AndroidActions.copyText(context, "رابط الامتحان", url)
                                showToast("تم نسخ رابط الامتحان")
                            },
                            onOpenUrl = { url ->
                                if (!AndroidActions.openInBrowser(context, url)) {
                                    showToast("تعذّر فتح المتصفح على هذا الجهاز")
                                }
                            },
                            onShareUrl = { title, url ->
                                AndroidActions.shareLink(context, title, url)
                            }
                        )

                        AppTab.HISTORY -> HistoryScreen(
                            history = history,
                            onCopyUrl = { url ->
                                AndroidActions.copyText(context, "رابط الامتحان", url)
                                showToast("تم نسخ الرابط")
                            },
                            onOpenUrl = { url ->
                                if (!AndroidActions.openInBrowser(context, url)) {
                                    showToast("تعذّر فتح المتصفح على هذا الجهاز")
                                }
                            },
                            onShareUrl = { title, url ->
                                AndroidActions.shareLink(context, title, url)
                            },
                            onDeleteItem = { id ->
                                val updated = history.filterNot { it.id == id }
                                history = updated
                                prefs.saveHistory(updated)
                                showToast("تم حذف الرابط من السجل")
                            },
                            onClearAll = {
                                history = emptyList()
                                prefs.saveHistory(emptyList())
                                showToast("تم مسح السجل بالكامل")
                            },
                            onGoToCreate = { currentTab = AppTab.CREATE }
                        )

                        AppTab.BRIDGE -> BridgeSetupScreen(
                            scriptUrl = scriptUrl,
                            onSaveScriptUrl = { url ->
                                if (url.isNotEmpty()) {
                                    val err = GoogleFormsBridgeClient.validateScriptUrl(url)
                                    if (err != null) {
                                        bridgeTestIsError = true
                                        bridgeTestMessage = err
                                        return@BridgeSetupScreen
                                    }
                                }
                                scriptUrl = url
                                prefs.saveScriptUrl(url)
                                bridgeTestIsError = false
                                bridgeTestMessage = if (url.isBlank()) {
                                    "تم مسح رابط السكربت."
                                } else {
                                    "تم حفظ الرابط بنجاح. اضغط «اختبار الاتصال» للتحقق من الجاهزية."
                                }
                                showToast(if (url.isBlank()) "تم مسح الرابط" else "تم حفظ رابط السكربت")
                            },
                            isTesting = isTestingBridge,
                            testMessage = bridgeTestMessage,
                            testIsError = bridgeTestIsError,
                            onTestConnection = { urlToTest ->
                                isTestingBridge = true
                                bridgeTestMessage = null
                                scope.launch {
                                    when (val res = GoogleFormsBridgeClient.testConnection(urlToTest)) {
                                        is BridgeResult.Success -> {
                                            scriptUrl = urlToTest
                                            prefs.saveScriptUrl(urlToTest)
                                            bridgeTestIsError = false
                                            bridgeTestMessage = res.data
                                        }
                                        is BridgeResult.Failure -> {
                                            bridgeTestIsError = true
                                            bridgeTestMessage = res.messageAr
                                        }
                                    }
                                    isTestingBridge = false
                                }
                            },
                            onCopyScriptCode = {
                                AndroidActions.copyText(context, "Google Apps Script", AppsScriptTemplate.CODE_GS)
                                showToast("تم نسخ كود السكربت بنجاح")
                            },
                            onOpenAppsScriptSite = {
                                if (!AndroidActions.openInBrowser(context, AppsScriptTemplate.SCRIPT_URL_HOME)) {
                                    showToast("تعذّر فتح المتصفح")
                                }
                            },
                            savedSummaries = savedSummaries,
                            onAddSummary = { title, subject, content ->
                                val item = SavedSummary(
                                    id = UUID.randomUUID().toString(),
                                    title = title,
                                    subject = subject,
                                    content = content,
                                    updatedAtMillis = System.currentTimeMillis()
                                )
                                val updated = listOf(item) + savedSummaries
                                savedSummaries = updated
                                prefs.saveSummaries(updated)
                                showToast("تم حفظ الملخص")
                            },
                            onDeleteSummary = { id ->
                                val updated = savedSummaries.filterNot { it.id == id }
                                savedSummaries = updated
                                prefs.saveSummaries(updated)
                                showToast("تم حذف الملخص")
                            },
                            onUseSummaryInCreate = { summary ->
                                examConfig = examConfig.copy(
                                    subject = summary.subject.ifBlank { examConfig.subject },
                                    source = QuestionSource.HYBRID,
                                    summaryText = summary.content
                                )
                                currentTab = AppTab.CREATE
                                showToast("تم تحميل الملخص في شاشة الإنشاء")
                            },
                            themeMode = themeMode,
                            onSelectTheme = { newMode ->
                                themeMode = newMode
                                prefs.saveTheme(newMode)
                            }
                        )
                    }
                }
            }
        }
    }
}
