package jo.examlink.app.storage

import android.content.Context
import jo.examlink.app.data.ExamHistoryEntry
import jo.examlink.app.data.SavedSummary
import jo.examlink.app.theme.AppThemeMode
import org.json.JSONArray
import org.json.JSONObject

class AppPreferences(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadTheme(): AppThemeMode =
        AppThemeMode.fromId(prefs.getString(KEY_THEME, AppThemeMode.WHITE.id))

    fun saveTheme(mode: AppThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.id).apply()
    }

    fun loadScriptUrl(): String =
        prefs.getString(KEY_SCRIPT_URL, "")?.trim().orEmpty()

    fun saveScriptUrl(url: String) {
        prefs.edit().putString(KEY_SCRIPT_URL, url.trim()).apply()
    }

    fun loadHistory(): List<ExamHistoryEntry> {
        val raw = prefs.getString(KEY_HISTORY, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        ExamHistoryEntry(
                            id = obj.optString("id"),
                            title = obj.optString("title"),
                            subject = obj.optString("subject"),
                            formUrl = obj.optString("formUrl"),
                            editUrl = obj.optString("editUrl"),
                            isJordanMinisterial = obj.optBoolean("isJordanMinisterial", false),
                            sessionLabel = obj.optString("sessionLabel"),
                            difficultyLabel = obj.optString("difficultyLabel"),
                            questionCount = obj.optInt("questionCount", 0),
                            pageCount = obj.optInt("pageCount", 1),
                            totalPoints = obj.optInt("totalPoints", 0),
                            createdAtMillis = obj.optLong("createdAtMillis", 0L),
                            sourceLabel = obj.optString("sourceLabel")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveHistory(entries: List<ExamHistoryEntry>) {
        val arr = JSONArray()
        entries.take(MAX_HISTORY_ITEMS).forEach { e ->
            arr.put(
                JSONObject().apply {
                    put("id", e.id)
                    put("title", e.title)
                    put("subject", e.subject)
                    put("formUrl", e.formUrl)
                    put("editUrl", e.editUrl)
                    put("isJordanMinisterial", e.isJordanMinisterial)
                    put("sessionLabel", e.sessionLabel)
                    put("difficultyLabel", e.difficultyLabel)
                    put("questionCount", e.questionCount)
                    put("pageCount", e.pageCount)
                    put("totalPoints", e.totalPoints)
                    put("createdAtMillis", e.createdAtMillis)
                    put("sourceLabel", e.sourceLabel)
                }
            )
        }
        prefs.edit().putString(KEY_HISTORY, arr.toString()).apply()
    }

    fun loadSummaries(): List<SavedSummary> {
        val raw = prefs.getString(KEY_SUMMARIES, null) ?: return defaultSampleSummaries()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        SavedSummary(
                            id = obj.optString("id"),
                            title = obj.optString("title"),
                            subject = obj.optString("subject"),
                            content = obj.optString("content"),
                            updatedAtMillis = obj.optLong("updatedAtMillis", 0L)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            defaultSampleSummaries()
        }
    }

    fun saveSummaries(items: List<SavedSummary>) {
        val arr = JSONArray()
        items.forEach { s ->
            arr.put(
                JSONObject().apply {
                    put("id", s.id)
                    put("title", s.title)
                    put("subject", s.subject)
                    put("content", s.content)
                    put("updatedAtMillis", s.updatedAtMillis)
                }
            )
        }
        prefs.edit().putString(KEY_SUMMARIES, arr.toString()).apply()
    }

    private fun defaultSampleSummaries(): List<SavedSummary> = listOf(
        SavedSummary(
            id = "sample_jordan_history",
            title = "نموذج ملخص: الاستقلال ومعركة الكرامة",
            subject = "تاريخ الأردن",
            content = """
                إمارة شرق الأردن: تأسست عام 1921 بقيادة الأمير عبدالله الأول بن الحسين.
                استقلال المملكة الأردنية الهاشمية: أُعلن في عام 1946 ونودي بالأمير عبدالله الأول ملكاً دستورياً.
                الدستور الأردني الحديث: صدر عام 1952 في عهد الملك طلال بن عبدالله ويعد من أكثر الدساتير تقدماً.
                تعريب قيادة الجيش العربي: قرار اتخذه الملك الحسين بن طلال عام 1956 لإنهاء خدمات كلوب باشا.
                معركة الكرامة: وقعت في عام 1968 وحقق فيها الجيش العربي الأردني نصراً تاريخياً مهماً.
            """.trimIndent(),
            updatedAtMillis = System.currentTimeMillis()
        )
    )

    companion object {
        private const val PREFS_NAME = "exam_link_prefs"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_SCRIPT_URL = "apps_script_url"
        private const val KEY_HISTORY = "exam_history_json"
        private const val KEY_SUMMARIES = "saved_summaries_json"
        private const val MAX_HISTORY_ITEMS = 120
    }
}
