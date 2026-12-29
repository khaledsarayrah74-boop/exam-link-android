package jo.examlink.app.data

import kotlin.random.Random

object ExamGenerator {

    val allBanks: List<SubjectBank> = listOf(
        JordanBankPart1.jordanHistory,
        JordanBankPart1.arabic,
        JordanBankPart1.islamic,
        JordanBankPart2.math,
        JordanBankPart2.physics,
        JordanBankPart2.chemistry,
        JordanBankPart3.biology,
        JordanBankPart3.english,
        JordanBankPart3.computer
    )

    val quickSubjectNames: List<String> = allBanks.map { it.displayName }

    fun findMatchingBank(subjectInput: String): SubjectBank? {
        val norm = normalizeSubject(subjectInput)
        if (norm.isEmpty()) return null

        // Exact alias or display name match first
        allBanks.firstOrNull { bank ->
            normalizeSubject(bank.displayName) == norm ||
                bank.aliases.any { normalizeSubject(it) == norm }
        }?.let { return it }

        // Partial contains match
        return allBanks.firstOrNull { bank ->
            val bankNorm = normalizeSubject(bank.displayName)
            norm.contains(bankNorm) || bankNorm.contains(norm) ||
                bank.aliases.any { alias ->
                    val a = normalizeSubject(alias)
                    a.length >= 3 && (norm.contains(a) || a.contains(norm))
                }
        }
    }

    fun generateExam(
        config: ExamConfig,
        random: Random = Random.Default
    ): GeneratedExam {
        val cleanSubject = config.subject.trim()
        val safeQuestions = config.questionCount.coerceIn(5, 40)
        val safePages = config.pageCount.coerceIn(1, minOf(10, safeQuestions))
        val safePoints = config.pointsPerQuestion.coerceIn(1, 5)
        val matchedBank = findMatchingBank(cleanSubject)
        val notices = mutableListOf<String>()

        val summaryQuestions = if (
            config.source == QuestionSource.SUMMARY || config.source == QuestionSource.HYBRID
        ) {
            if (config.summaryText.isNotBlank()) {
                val targetFromSummary = if (config.source == QuestionSource.SUMMARY) {
                    safeQuestions
                } else {
                    (safeQuestions / 2).coerceAtLeast(1)
                }
                SummaryQuizGenerator.generateFromSummary(
                    summaryText = config.summaryText,
                    targetCount = targetFromSummary,
                    preferredDifficulty = config.difficulty,
                    random = random
                )
            } else {
                emptyList()
            }
        } else {
            emptyList()
        }

        val selected = mutableListOf<QuestionItem>()
        val usedTexts = mutableSetOf<String>()

        fun addIfUnique(q: QuestionItem) {
            val key = SummaryQuizGenerator.normalizeForCompare(q.text)
            if (key in usedTexts) return
            usedTexts.add(key)
            selected.add(shuffleOptions(q, safePoints, random))
        }

        // Priority 1: summary questions when requested
        if (config.source == QuestionSource.SUMMARY || config.source == QuestionSource.HYBRID) {
            summaryQuestions.forEach { if (selected.size < safeQuestions) addIfUnique(it) }
            if (config.source == QuestionSource.SUMMARY && config.summaryText.isBlank()) {
                notices.add("لم تضف نص ملخص، تم الاستعانة ببنك الأسئلة الداخلي لإكمال الامتحان.")
            } else if (config.source == QuestionSource.SUMMARY && selected.size < safeQuestions) {
                notices.add("الملخص القصير أنتج ${selected.size} أسئلة فقط؛ سيتم إكمال الباقي من البنك أو القوالب.")
            }
        }

        // Priority 2: matching internal Jordanian bank
        val remainingNeeded = safeQuestions - selected.size
        if (remainingNeeded > 0 && matchedBank != null) {
            val bankOrdered = orderByDifficulty(matchedBank.questions, config.difficulty, random)
            bankOrdered.forEach { if (selected.size < safeQuestions) addIfUnique(it) }
        }

        // Priority 3: cross-subject template notice or extra generic study questions
        if (selected.size < safeQuestions) {
            if (matchedBank == null) {
                notices.add(
                    "المادة «$cleanSubject» غير موجودة في البنك المدمج؛ يمكنك لصق ملخص الدرس لتوليد أسئلة مخصصة 100%."
                )
            } else {
                notices.add(
                    "تم الوصول إلى حد أسئلة البنك المتاحة لهذه المادة (${matchedBank.questions.size}) وأُكمل الباقي بأسئلة مراجعة منظمة."
                )
            }
            val extras = buildStructuredTemplateQuestions(
                subject = cleanSubject,
                session = config.session,
                isMinisterial = config.isJordanMinisterial,
                difficulty = config.difficulty,
                needed = safeQuestions - selected.size,
                random = random
            )
            extras.forEach { if (selected.size < safeQuestions) addIfUnique(it) }
        }

        val finalQuestions = selected.take(safeQuestions)
        val totalPoints = finalQuestions.sumOf { it.points }

        val title = buildTitle(config, cleanSubject)
        val description = buildDescription(config, cleanSubject, finalQuestions.size, safePages, totalPoints)

        return GeneratedExam(
            title = title,
            description = description,
            subject = cleanSubject,
            isJordanMinisterial = config.isJordanMinisterial,
            session = config.session,
            difficulty = config.difficulty,
            pageCount = safePages,
            pointsPerQuestion = safePoints,
            totalPoints = totalPoints,
            includeStudentName = config.includeStudentName,
            questions = finalQuestions,
            notices = notices,
            matchedBankName = matchedBank?.displayName,
            summaryQuestionCount = finalQuestions.count { it.origin == "summary" }
        )
    }

    private fun orderByDifficulty(
        source: List<QuestionItem>,
        difficulty: Difficulty,
        random: Random
    ): List<QuestionItem> {
        return when (difficulty) {
            Difficulty.MIXED -> {
                val easy = source.filter { it.difficulty == Difficulty.EASY }.shuffled(random)
                val med = source.filter { it.difficulty == Difficulty.MEDIUM }.shuffled(random)
                val hard = source.filter { it.difficulty == Difficulty.HARD }.shuffled(random)
                val interleaved = mutableListOf<QuestionItem>()
                val maxLen = maxOf(easy.size, med.size, hard.size)
                for (i in 0 until maxLen) {
                    if (i < easy.size) interleaved.add(easy[i])
                    if (i < med.size) interleaved.add(med[i])
                    if (i < hard.size) interleaved.add(hard[i])
                }
                interleaved
            }
            else -> {
                val exact = source.filter { it.difficulty == difficulty }.shuffled(random)
                val others = source.filter { it.difficulty != difficulty }.shuffled(random)
                exact + others
            }
        }
    }

    private fun shuffleOptions(
        q: QuestionItem,
        points: Int,
        random: Random
    ): QuestionItem {
        val correctText = q.options.getOrNull(q.correctIndex) ?: return q.copy(points = points)
        val shuffled = q.options.shuffled(random)
        val newIndex = shuffled.indexOf(correctText).coerceAtLeast(0)
        return q.copy(
            options = shuffled,
            correctIndex = newIndex,
            points = points
        )
    }

    private fun buildTitle(config: ExamConfig, subject: String): String {
        val yearSuffix = if (config.customYear.isNotBlank()) " ${config.customYear.trim()}" else ""
        return if (config.isJordanMinisterial) {
            "امتحانات وزارية - الأردن | $subject (${config.session.labelAr}$yearSuffix)"
        } else {
            "امتحان $subject - ${config.difficulty.labelAr}"
        }
    }

    private fun buildDescription(
        config: ExamConfig,
        subject: String,
        questionCount: Int,
        pageCount: Int,
        totalPoints: Int
    ): String = buildString {
        if (config.isJordanMinisterial) {
            appendLine("النمط: امتحانات وزارية - الأردن")
            appendLine("الدورة: ${config.session.labelAr}")
        }
        appendLine("المادة: $subject")
        appendLine("مستوى الصعوبة: ${config.difficulty.labelAr}")
        appendLine("عدد الصفحات: $pageCount | عدد الأسئلة: $questionCount | العلامة الكلية: $totalPoints")
        appendLine()
        append("بعد الإرسال اضغط «عرض النتيجة» للحصول على العلامة والتصحيح الفوري مع الشرح من Google Forms.")
    }

    private fun buildStructuredTemplateQuestions(
        subject: String,
        session: MinisterialSession,
        isMinisterial: Boolean,
        difficulty: Difficulty,
        needed: Int,
        random: Random
    ): List<QuestionItem> {
        val examLabel = if (isMinisterial) "الامتحان الوزاري (${session.labelAr})" else "الاختبار"
        val pool = listOf(
            QuestionItem(
                text = "عند الاستعداد لـ $examLabel في مادة «$subject»، ما الخطوة الأولى الأهم لضمان إجابة دقيقة؟",
                options = listOf(
                    "قراءة المطلوب كاملاً وتحديد الكلمات المفتاحية قبل اختيار الإجابة",
                    "اختيار أول خيار دون قراءة بقية الخيارات",
                    "ترك الأسئلة الصعبة نهائياً دون مراجعة",
                    "تغيير الإجابة الصحيحة عشوائياً في اللحظة الأخيرة"
                ),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "فهم صيغة السؤال والكلمات المفتاحية يقلل الأخطاء الناتجة عن التسرع.",
                topic = "مهارات الامتحان",
                origin = "template"
            ),
            QuestionItem(
                text = "في أسئلة الفهم والتطبيق لمادة «$subject»، كيف يُفضّل التعامل مع الخيارات المتقاربة؟",
                options = listOf(
                    "استبعاد الخيارات الخاطئة منطقياً ثم مقارنة الأدق بمفاهيم الوحدة",
                    "اختيار أطول جملة دائماً دون تحليل",
                    "اختيار الخيار الأخير باستمرار",
                    "الاعتماد على التخمين دون الرجوع للقاعدة"
                ),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "أسلوب الاستبعاد يرفع دقة الاختيار عند تقارب البدائل في الاختبارات الموضوعية.",
                topic = "استراتيجية الحل",
                origin = "template"
            ),
            QuestionItem(
                text = "ما الطريقة الأنسب لتوزيع الوقت أثناء حل أسئلة «$subject» متعددة الصفحات؟",
                options = listOf(
                    "تخصيص وقت متوازن لكل صفحة وترك دقائق في النهاية للمراجعة",
                    "قضاء معظم الوقت في أول سؤالين فقط",
                    "إنهاء الاختبار بسرعة دون التحقق من المطلوب",
                    "عدم الانتقال للصفحة التالية إطلاقاً"
                ),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "إدارة الوقت تمنحك فرصة عادلة لحل جميع الأسئلة ومراجعة الإجابات غير المؤكدة.",
                topic = "إدارة الوقت",
                origin = "template"
            ),
            QuestionItem(
                text = "لتحقيق أفضل نتيجة في أسئلة المستويات العليا لمادة «$subject»، ما المهارة الأهم؟",
                options = listOf(
                    "ربط القاعدة أو القانون بمعطيات السؤال خطوة بخطوة",
                    "حفظ الإجابات كحروف فقط دون فهم السبب",
                    "تجاهل الشروط والقيود المذكورة في نص السؤال",
                    "الاكتفاء بعناوين الدروس دون تطبيق"
                ),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "الربط المنطقي بين المعطيات والقاعدة يمنع الوقوع في المشتتات الدقيقة.",
                topic = "التحليل",
                origin = "template"
            ),
            QuestionItem(
                text = "بعد الانتهاء من حل نموذج «$subject» وإرساله، ما أفضل طريقة للاستفادة من التصحيح الفوري؟",
                options = listOf(
                    "قراءة شرح كل سؤال أخطأت فيه وتدوين القاعدة في ملخص المراجعة",
                    "إغلاق الصفحة مباشرة دون رؤية العلامة",
                    "إعادة الحل دون قراءة التغذية الراجعة",
                    "التركيز على رقم العلامة فقط وتجاهل الأخطاء"
                ),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تحليل الأخطاء عبر التغذية الراجعة الفورية يثبّت المعلومة ويمنع تكرار الخطأ.",
                topic = "المراجعة",
                origin = "template"
            ),
            QuestionItem(
                text = "عند مراجعة مسودة إجابات «$subject»، متى يُنصح بتغيير إجابتك الأولى؟",
                options = listOf(
                    "عند اكتشاف دليل علمي واضح أو خطأ محدد في قراءة المعطيات",
                    "عند الشعور بالتردد البسيط فقط",
                    "عندما تتكرر نفس الحرف مرتين متتاليتين",
                    "عند بقاء ثوانٍ معدودة دون قراءة السؤال"
                ),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يُغيَّر الجواب فقط عند وجود سبب علمي أو لغوي مؤكد لا بمجرد الشك.",
                topic = "المراجعة",
                origin = "template"
            )
        )

        val expanded = mutableListOf<QuestionItem>()
        var round = 1
        while (expanded.size < needed) {
            pool.shuffled(random).forEach { q ->
                if (expanded.size < needed) {
                    val label = if (round == 1) q.text else "[مراجعة $round] ${q.text}"
                    expanded.add(q.copy(text = label, difficulty = difficulty))
                }
            }
            round++
        }
        return expanded
    }

    private fun normalizeSubject(input: String): String {
        val base = SummaryQuizGenerator.normalizeForCompare(input)
        return base.removePrefix("ال").trim()
    }
}
