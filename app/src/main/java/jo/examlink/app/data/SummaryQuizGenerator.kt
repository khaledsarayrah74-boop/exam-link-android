package jo.examlink.app.data

import kotlin.random.Random

/**
 * Generates multiple-choice questions locally from user-provided Arabic or English study summaries
 * without any paid APIs or external network calls.
 */
object SummaryQuizGenerator {

    private data class DefinitionFact(val term: String, val definition: String, val rawSentence: String)

    private val stopWords = setOf(
        "في", "من", "على", "إلى", "عن", "مع", "هذا", "هذه", "ذلك", "تلك", "التي", "الذي",
        "الذين", "وهو", "وهي", "كما", "أن", "إن", "كان", "كانت", "تكون", "يكون", "بين",
        "بعد", "قبل", "عند", "كل", "بعض", "غير", "أو", "ثم", "حتى", "إذا", "لأن", "حيث",
        "the", "and", "for", "with", "that", "this", "from", "are", "was", "were", "into", "about"
    )

    fun generateFromSummary(
        summaryText: String,
        targetCount: Int,
        preferredDifficulty: Difficulty,
        random: Random = Random.Default
    ): List<QuestionItem> {
        val sentences = extractCleanSentences(summaryText)
        if (sentences.isEmpty()) return emptyList()

        val definitions = extractDefinitions(sentences)
        val termPool = definitions.map { it.term }.distinct()
        val defPool = definitions.map { it.definition }.distinct()
        val keywordPool = extractKeywordPool(sentences)

        val generated = mutableListOf<QuestionItem>()
        val usedPrompts = mutableSetOf<String>()

        fun addUnique(q: QuestionItem) {
            val key = q.text.trim()
            if (key in usedPrompts) return
            if (q.options.size != 4 || q.options.distinct().size != 4) return
            if (q.correctIndex !in 0..3) return
            usedPrompts.add(key)
            generated.add(q)
        }

        // 1) Definition -> "ما المقصود بـ ...؟" and reverse "أي مصطلح يعبّر عن ...؟"
        definitions.forEach { fact ->
            val distractorDefs = pickDistractors(fact.definition, defPool, 3, random) {
                genericDefinitionDistractors(fact.term)
            }
            val q1 = buildShuffledQuestion(
                text = "بناءً على الملخص: ما المقصود بـ «${fact.term}»؟",
                correctOption = fact.definition,
                distractors = distractorDefs,
                difficulty = Difficulty.EASY,
                explanation = "ورد في الملخص: ${fact.rawSentence}",
                topic = "من الملخص",
                origin = "summary",
                random = random
            )
            addUnique(q1)

            if (termPool.size >= 2) {
                val distractorTerms = pickDistractors(fact.term, termPool, 3, random) {
                    keywordPool.filter { it != fact.term && it.length >= 3 }
                }
                if (distractorTerms.size == 3) {
                    val q2 = buildShuffledQuestion(
                        text = "أي مما يأتي يعبّر عن الوصف التالي: «${shorten(fact.definition, 95)}»؟",
                        correctOption = fact.term,
                        distractors = distractorTerms,
                        difficulty = Difficulty.MEDIUM,
                        explanation = "المصطلح الصحيح هو «${fact.term}» كما ورد في الملخص: ${fact.rawSentence}",
                        topic = "من الملخص",
                        origin = "summary",
                        random = random
                    )
                    addUnique(q2)
                }
            }
        }

        // 2) Year / 4-digit numeric facts
        val yearRegex = Regex("""\b(1[5-9]\d{2}|20\d{2})\b""")
        val allYears = yearRegex.findAll(summaryText).map { it.value }.distinct().toList()
        sentences.forEach { sentence ->
            val yearMatch = yearRegex.find(sentence) ?: return@forEach
            val year = yearMatch.value
            val yearInt = year.toIntOrNull() ?: return@forEach
            val promptSentence = sentence.replaceFirst(year, "____")
            val candidates = (allYears.filter { it != year } + listOf(
                (yearInt - 4).toString(),
                (yearInt + 5).toString(),
                (yearInt - 10).toString(),
                (yearInt + 2).toString(),
                (yearInt + 12).toString()
            )).distinct().filter { it != year && it.toIntOrNull() in 1400..2035 }
            val distractors = candidates.take(3)
            if (distractors.size == 3) {
                addUnique(
                    buildShuffledQuestion(
                        text = "أكمل التاريخ الصحيح وفقاً للملخص: $promptSentence",
                        correctOption = year,
                        distractors = distractors,
                        difficulty = Difficulty.EASY,
                        explanation = "التاريخ الصحيح هو $year كما جاء في النص: $sentence",
                        topic = "التواريخ والأرقام",
                        origin = "summary",
                        random = random
                    )
                )
            }
        }

        // 3) Cause / effect templates
        val causeMarkers = listOf("يؤدي إلى", "يؤدي الى", "ينتج عنه", "ينتج عن", "بسبب")
        sentences.forEach { sentence ->
            val marker = causeMarkers.firstOrNull { sentence.contains(it) } ?: return@forEach
            val parts = sentence.split(marker, limit = 2).map { it.trim().trim('،', '.', '؛') }
            if (parts.size != 2 || parts[0].length < 8 || parts[1].length < 8) return@forEach
            val correct = shorten(parts[1], 90)
            val distractors = pickDistractors(correct, defPool + sentences.map { shorten(it, 75) }, 3, random) {
                listOf(
                    "عدم حدوث أي تغيّر يُذكر",
                    "عكس النتيجة المذكورة في النص",
                    "إلغاء جميع العوامل السابقة"
                )
            }
            val prompt = if (marker == "بسبب") {
                "وفقاً للملخص: ما سبب «${shorten(parts[0], 85)}»؟"
            } else {
                "وفقاً للملخص: ماذا ينتج عن «${shorten(parts[0], 85)}»؟"
            }
            addUnique(
                buildShuffledQuestion(
                    text = prompt,
                    correctOption = correct,
                    distractors = distractors,
                    difficulty = Difficulty.HARD,
                    explanation = "الإجابة مستخلصة مباشرة من الملخص: $sentence",
                    topic = "فهم وتحليل",
                    origin = "summary",
                    random = random
                )
            )
        }

        // 4) Cloze fill-in-the-blank from informative sentences
        sentences.forEach { sentence ->
            if (generated.size >= targetCount * 2) return@forEach
            val words = sentence.split(Regex("\\s+"))
                .map { it.trim('،', '.', '؛', ':', '(', ')', '«', '»', '"', '!', '?') }
                .filter { it.length >= 4 && it.lowercase() !in stopWords && !it.all { ch -> ch.isDigit() } }
            val chosen = words.maxByOrNull { it.length } ?: return@forEach
            if (!sentence.contains(chosen)) return@forEach
            val distractors = pickDistractors(chosen, keywordPool + termPool, 3, random) {
                listOf("المتغير الثانوي", "المفهوم العام", "العنصر البديل")
            }
            val masked = sentence.replaceFirst(chosen, "________")
            if (masked == sentence) return@forEach
            addUnique(
                buildShuffledQuestion(
                    text = "املأ الفراغ بالكلمة الأنسب حسب الملخص: $masked",
                    correctOption = chosen,
                    distractors = distractors,
                    difficulty = Difficulty.MEDIUM,
                    explanation = "الجملة الكاملة من الملخص: $sentence",
                    topic = "إكمال الفراغ",
                    origin = "summary",
                    random = random
                )
            )
        }

        val ordered = when (preferredDifficulty) {
            Difficulty.MIXED -> generated.shuffled(random)
            else -> generated.sortedBy {
                if (it.difficulty == preferredDifficulty) 0 else 1
            }
        }
        return ordered.take(targetCount)
    }

    private fun extractCleanSentences(text: String): List<String> {
        return text
            .replace("\r\n", "\n")
            .split(Regex("[\n.؟!]+"))
            .map { line ->
                line.trim()
                    .replace(Regex("^[-•*\\d)+.]+\\s*"), "")
                    .trim()
            }
            .filter { it.length >= 16 }
            .distinct()
    }

    private fun extractDefinitions(sentences: List<String>): List<DefinitionFact> {
        val result = mutableListOf<DefinitionFact>()
        val separators = listOf(":", "هو", "هي", "يُعرف بأنه", "تعرف بأنها", "يعرف بأنه", "تُعرف بأنها", "=")
        for (s in sentences) {
            for (sep in separators) {
                val pattern = if (sep.length == 1) sep else " $sep "
                if (!s.contains(pattern)) continue
                val parts = s.split(pattern, limit = 2).map { it.trim().trim('،', '؛', '-') }
                if (parts.size == 2 && parts[0].length in 3..45 && parts[1].length >= 10) {
                    result.add(DefinitionFact(parts[0], shorten(parts[1], 100), s))
                    break
                }
            }
        }
        return result.distinctBy { it.term }
    }

    private fun extractKeywordPool(sentences: List<String>): List<String> {
        return sentences
            .flatMap { it.split(Regex("\\s+")) }
            .map { it.trim('،', '.', '؛', ':', '(', ')', '«', '»', '"', '!', '?') }
            .filter { it.length in 4..24 && it.lowercase() !in stopWords && !it.all { ch -> ch.isDigit() } }
            .distinct()
    }

    private fun pickDistractors(
        correct: String,
        pool: List<String>,
        count: Int,
        random: Random,
        fallbackProvider: () -> List<String>
    ): List<String> {
        val normalizedCorrect = normalizeForCompare(correct)
        val filtered = pool
            .map { it.trim() }
            .filter { it.isNotEmpty() && normalizeForCompare(it) != normalizedCorrect }
            .distinctBy { normalizeForCompare(it) }
            .shuffled(random)
            .toMutableList()

        if (filtered.size < count) {
            fallbackProvider().forEach { fb ->
                if (normalizeForCompare(fb) != normalizedCorrect &&
                    filtered.none { normalizeForCompare(it) == normalizeForCompare(fb) }
                ) {
                    filtered.add(fb)
                }
            }
        }
        return filtered.take(count)
    }

    private fun genericDefinitionDistractors(term: String): List<String> = listOf(
        "مفهوم فرعي لا يرتبط مباشرة بـ «$term»",
        "إجراء ثانوي يُستخدم خارج سياق «$term»",
        "وصف عام يعاكس المعنى المذكور في الملخص"
    )

    private fun buildShuffledQuestion(
        text: String,
        correctOption: String,
        distractors: List<String>,
        difficulty: Difficulty,
        explanation: String,
        topic: String,
        origin: String,
        random: Random
    ): QuestionItem {
        val allOptions = (listOf(correctOption) + distractors).shuffled(random)
        val correctIndex = allOptions.indexOf(correctOption)
        return QuestionItem(
            text = text,
            options = allOptions,
            correctIndex = correctIndex,
            difficulty = difficulty,
            explanation = explanation,
            topic = topic,
            origin = origin
        )
    }

    private fun shorten(s: String, maxLen: Int): String =
        if (s.length <= maxLen) s else s.take(maxLen - 1).substringBeforeLast(' ') + "…"

    fun normalizeForCompare(input: String): String =
        input.trim()
            .lowercase()
            .replace("أ", "ا")
            .replace("إ", "ا")
            .replace("آ", "ا")
            .replace("ة", "ه")
            .replace("ى", "ي")
            .replace(Regex("[\\u064B-\\u0652]"), "")
            .replace(Regex("\\s+"), " ")
}
