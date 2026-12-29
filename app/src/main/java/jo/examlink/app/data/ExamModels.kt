package jo.examlink.app.data

enum class Difficulty(val id: String, val labelAr: String) {
    EASY("easy", "سهل"),
    MEDIUM("medium", "متوسط"),
    HARD("hard", "صعب"),
    MIXED("mixed", "متنوع");

    companion object {
        fun fromId(id: String?): Difficulty =
            entries.firstOrNull { it.id == id } ?: MIXED
    }
}

enum class MinisterialSession(val id: String, val labelAr: String) {
    SUPPLEMENTARY("supplementary", "تكميلي"),
    WINTER("winter", "شتوي"),
    SUMMER("summer", "صيفي"),
    MOCK("mock", "تجريبي");

    companion object {
        fun fromId(id: String?): MinisterialSession =
            entries.firstOrNull { it.id == id } ?: SUMMER
    }
}

enum class QuestionSource(val id: String, val labelAr: String, val subtitleAr: String) {
    BANK("bank", "بنك الأسئلة", "أسئلة داخلية مصنفة"),
    SUMMARY("summary", "من ملخصي", "توليد من النص المضاف"),
    HYBRID("hybrid", "مدمج", "الملخص مع بنك الأسئلة")
}

data class QuestionItem(
    val text: String,
    val options: List<String>,
    val correctIndex: Int,
    val difficulty: Difficulty,
    val explanation: String,
    val topic: String = "",
    val points: Int = 1,
    val origin: String = "bank"
)

data class SubjectBank(
    val id: String,
    val displayName: String,
    val aliases: List<String>,
    val questions: List<QuestionItem>
)

data class ExamConfig(
    val subject: String,
    val pageCount: Int,
    val questionCount: Int,
    val isJordanMinisterial: Boolean,
    val session: MinisterialSession,
    val difficulty: Difficulty,
    val source: QuestionSource,
    val summaryText: String,
    val includeStudentName: Boolean = true,
    val pointsPerQuestion: Int = 1,
    val customYear: String = ""
)

data class GeneratedExam(
    val title: String,
    val description: String,
    val subject: String,
    val isJordanMinisterial: Boolean,
    val session: MinisterialSession,
    val difficulty: Difficulty,
    val pageCount: Int,
    val pointsPerQuestion: Int,
    val totalPoints: Int,
    val includeStudentName: Boolean,
    val questions: List<QuestionItem>,
    val notices: List<String> = emptyList(),
    val matchedBankName: String? = null,
    val summaryQuestionCount: Int = 0
)

data class ExamHistoryEntry(
    val id: String,
    val title: String,
    val subject: String,
    val formUrl: String,
    val editUrl: String = "",
    val isJordanMinisterial: Boolean,
    val sessionLabel: String,
    val difficultyLabel: String,
    val questionCount: Int,
    val pageCount: Int,
    val totalPoints: Int,
    val createdAtMillis: Long,
    val sourceLabel: String = ""
)

data class SavedSummary(
    val id: String,
    val title: String,
    val subject: String,
    val content: String,
    val updatedAtMillis: Long
)

data class CreatedFormResult(
    val formId: String,
    val formUrl: String,
    val editUrl: String,
    val title: String,
    val questionCount: Int,
    val pageCount: Int,
    val totalPoints: Int
)
