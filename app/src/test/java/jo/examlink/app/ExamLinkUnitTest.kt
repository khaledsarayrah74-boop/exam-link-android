package jo.examlink.app

import jo.examlink.app.data.Difficulty
import jo.examlink.app.data.ExamConfig
import jo.examlink.app.data.ExamGenerator
import jo.examlink.app.data.MinisterialSession
import jo.examlink.app.data.QuestionSource
import jo.examlink.app.data.SummaryQuizGenerator
import jo.examlink.app.network.AppsScriptTemplate
import jo.examlink.app.network.BridgeResult
import jo.examlink.app.network.GoogleFormsBridgeClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ExamLinkUnitTest {

    @Test
    fun allBuiltInQuestionBanks_areValidAndComplete() {
        assertEquals(9, ExamGenerator.allBanks.size)
        ExamGenerator.allBanks.forEach { bank ->
            assertTrue("Bank ${bank.id} should have >= 20 questions", bank.questions.size >= 20)
            bank.questions.forEachIndexed { idx, q ->
                assertTrue("${bank.id}[$idx] blank text", q.text.isNotBlank())
                assertEquals("${bank.id}[$idx] must have 4 options", 4, q.options.size)
                assertEquals(
                    "${bank.id}[$idx] options must be unique",
                    4,
                    q.options.map { it.trim() }.distinct().size
                )
                assertTrue("${bank.id}[$idx] bad correctIndex", q.correctIndex in 0..3)
                assertTrue("${bank.id}[$idx] blank explanation", q.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun subjectMatching_handlesArabicVariations() {
        assertEquals("jordan_history", ExamGenerator.findMatchingBank("تاريخ الاردن")?.id)
        assertEquals("physics", ExamGenerator.findMatchingBank("فيزياء")?.id)
        assertEquals("arabic", ExamGenerator.findMatchingBank("عربي")?.id)
        assertEquals("english", ExamGenerator.findMatchingBank("انجليزي")?.id)
        assertEquals("biology", ExamGenerator.findMatchingBank("علوم حياتية")?.id)
        assertEquals("islamic", ExamGenerator.findMatchingBank("دين")?.id)
        assertEquals("computer", ExamGenerator.findMatchingBank("علوم الحاسوب")?.id)
        assertNull(ExamGenerator.findMatchingBank("مادة خيالية غير موجودة"))
    }

    @Test
    fun generateExam_jordanMinisterial_preservesCorrectAnswersAfterShuffling() {
        val bank = ExamGenerator.findMatchingBank("تاريخ الأردن")!!
        val originalCorrectTexts = bank.questions.associate { it.text to it.options[it.correctIndex] }

        val config = ExamConfig(
            subject = "تاريخ الأردن",
            pageCount = 3,
            questionCount = 15,
            isJordanMinisterial = true,
            session = MinisterialSession.SUPPLEMENTARY,
            difficulty = Difficulty.MIXED,
            source = QuestionSource.BANK,
            summaryText = "",
            includeStudentName = true,
            pointsPerQuestion = 2,
            customYear = "2026"
        )
        val exam = ExamGenerator.generateExam(config, Random(42))

        assertTrue(exam.title.contains("امتحانات وزارية - الأردن"))
        assertTrue(exam.title.contains("تكميلي"))
        assertTrue(exam.title.contains("2026"))
        assertEquals(15, exam.questions.size)
        assertEquals(3, exam.pageCount)
        assertEquals(30, exam.totalPoints)

        exam.questions.forEach { q ->
            val expectedCorrect = originalCorrectTexts[q.text]
            assertNotNull("Expected bank question text: ${q.text}", expectedCorrect)
            assertEquals(expectedCorrect, q.options[q.correctIndex])
        }
    }

    @Test
    fun generateExam_allMinisterialSessions_appearInTitle() {
        MinisterialSession.entries.forEach { session ->
            val exam = ExamGenerator.generateExam(
                ExamConfig(
                    subject = "الفيزياء",
                    pageCount = 2,
                    questionCount = 10,
                    isJordanMinisterial = true,
                    session = session,
                    difficulty = Difficulty.HARD,
                    source = QuestionSource.BANK,
                    summaryText = ""
                ),
                Random(7)
            )
            assertTrue(exam.title.contains(session.labelAr))
            assertTrue(exam.description.contains("امتحانات وزارية - الأردن"))
        }
    }

    @Test
    fun generateExam_customUnknownSubject_addsHelpfulNotice() {
        val exam = ExamGenerator.generateExam(
            ExamConfig(
                subject = "القانون التجاري",
                pageCount = 2,
                questionCount = 8,
                isJordanMinisterial = false,
                session = MinisterialSession.MOCK,
                difficulty = Difficulty.MEDIUM,
                source = QuestionSource.BANK,
                summaryText = ""
            ),
            Random(1)
        )
        assertEquals(8, exam.questions.size)
        assertTrue(exam.notices.any { it.contains("القانون التجاري") })
    }

    @Test
    fun summaryQuizGenerator_createsValidMcqsFromArabicNotes() {
        val summary = """
            إمارة شرق الأردن: تأسست عام 1921 بقيادة الأمير عبدالله الأول بن الحسين.
            استقلال الأردن: أُعلن في عام 1946 وتحولت الإمارة إلى مملكة دستورية.
            الدستور الأردني: صدر عام 1952 ويؤكد أن الأمة مصدر السلطات.
            تعريب قيادة الجيش: قرار تاريخي اتُّخذ عام 1956 يؤدي إلى تعزيز السيادة الوطنية.
        """.trimIndent()

        val questions = SummaryQuizGenerator.generateFromSummary(
            summaryText = summary,
            targetCount = 10,
            preferredDifficulty = Difficulty.MIXED,
            random = Random(99)
        )
        assertTrue("Expected at least 5 summary questions, got ${questions.size}", questions.size >= 5)
        questions.forEach { q ->
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.distinct().size)
            assertTrue(q.correctIndex in 0..3)
            assertEquals("summary", q.origin)
            assertTrue(q.explanation.isNotBlank())
        }
    }

    @Test
    fun bridgeClient_validatesUrlsProperly() {
        assertNotNull(GoogleFormsBridgeClient.validateScriptUrl(""))
        assertNotNull(GoogleFormsBridgeClient.validateScriptUrl("https://example.com/exec"))
        assertNotNull(GoogleFormsBridgeClient.validateScriptUrl("https://script.google.com/home/projects/123/edit"))
        assertNull(GoogleFormsBridgeClient.validateScriptUrl("https://script.google.com/macros/s/AKfycb123/exec"))
        assertNull(GoogleFormsBridgeClient.validateScriptUrl("https://script.google.com/macros/s/AKfycb123/exec?v=1"))
    }

    @Test
    fun bridgeClient_parsesResponsesAndHtmlAuthError() {
        val dummyExam = ExamGenerator.generateExam(
            ExamConfig("الرياضيات", 2, 10, true, MinisterialSession.WINTER, Difficulty.EASY, QuestionSource.BANK, ""),
            Random(3)
        )
        val payload = GoogleFormsBridgeClient.buildPayloadJson(dummyExam)
        assertEquals(10, payload.getJSONArray("questions").length())
        assertEquals(2, payload.getInt("pageCount"))

        val htmlResp = "<!DOCTYPE html><html><body>Sign in</body></html>"
        val htmlRes = GoogleFormsBridgeClient.parseCreateResponse(htmlResp, dummyExam)
        assertTrue(htmlRes is BridgeResult.Failure)
        assertTrue((htmlRes as BridgeResult.Failure).messageAr.contains("Anyone"))

        val okJson = """
            {"ok":true,"formId":"abc","formUrl":"https://docs.google.com/forms/d/e/123/viewform","editUrl":"https://docs.google.com/forms/d/abc/edit","title":"اختبار","questionCount":10,"pageCount":2,"totalPoints":10}
        """.trimIndent()
        val okRes = GoogleFormsBridgeClient.parseCreateResponse(okJson, dummyExam)
        assertTrue(okRes is BridgeResult.Success)
        assertEquals(
            "https://docs.google.com/forms/d/e/123/viewform",
            (okRes as BridgeResult.Success).data.formUrl
        )

        val errJson = """{"ok":false,"error":"قائمة الأسئلة فارغة."}"""
        val errRes = GoogleFormsBridgeClient.parseCreateResponse(errJson, dummyExam)
        assertTrue(errRes is BridgeResult.Failure)
        assertFalse((errRes as BridgeResult.Failure).messageAr.isBlank())
    }

    @Test
    fun appsScriptTemplate_containsEssentialQuizMethods() {
        val code = AppsScriptTemplate.CODE_GS
        assertTrue(code.contains("function doGet(e)"))
        assertTrue(code.contains("function doPost(e)"))
        assertTrue(code.contains("FormApp.create"))
        assertTrue(code.contains("setIsQuiz(true)"))
        assertTrue(code.contains("setPoints("))
        assertTrue(code.contains("setFeedbackForCorrect"))
        assertTrue(code.contains("setFeedbackForIncorrect"))
        assertTrue(code.contains("addPageBreakItem"))
        assertTrue(code.contains("getPublishedUrl()"))
    }
}
