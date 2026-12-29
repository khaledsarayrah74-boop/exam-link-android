package jo.examlink.app.data

object JordanBankPart3 {

    val biology = SubjectBank(
        id = "biology",
        displayName = "الأحياء",
        aliases = listOf("الأحياء", "الاحياء", "علوم حياتية", "العلوم الحياتية", "أحياء", "احياء", "بيولوجيا"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "ما العضيّة الخلوية المسؤولة عن إنتاج معظم جزيئات الطاقة ATP في الخلية حقيقية النواة؟",
                options = listOf("الميتوكندريا", "جهاز غولجي", "الرايبوسوم", "الأجسام الحالة"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تُعرف الميتوكندريا بمركز الطاقة في الخلية حيث تحدث معظم مراحل التنفس الخلوي.",
                topic = "الخلية والطاقة"
            ),
            QuestionItem(
                text = "أي قاعدة نيتروجينية توجد في جزيء RNA ولا توجد في DNA؟",
                options = listOf("اليوراسيل (U)", "الثايمين (T)", "الأدينين (A)", "الجوانين (G)"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يحتوي RNA على اليوراسيل بدلاً من الثايمين الموجود في DNA.",
                topic = "الوراثة الجزيئية"
            ),
            QuestionItem(
                text = "ما العضو المسؤول عن إنتاج الأنسولين لتنظيم مستوى السكر في الدم؟",
                options = listOf("البنكرياس", "الكبد", "الكليتان", "الطحال"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تفرز خلايا بيتا في جزر لانغرهانس داخل البنكرياس هرمون الأنسولين.",
                topic = "الهرمونات"
            ),
            QuestionItem(
                text = "كم عدد الكروموسومات في الخلية الجسمية الطبيعية للإنسان؟",
                options = listOf("46 كروموسوماً", "23 كروموسوماً", "44 كروموسوماً", "92 كروموسوماً"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "الخلية الجسمية ثنائية المجموعة الكروموسومية (2n = 46)، أما الجاميتات فأحادية (n = 23).",
                topic = "الانقسام الخلوي"
            ),
            QuestionItem(
                text = "ما نوع الانقسام الذي ينتج عنه أربع خلايا جنسية (جاميتات) بنصف عدد الكروموسومات؟",
                options = listOf("الانقسام المنصف", "الانقسام المتساوي", "الانشطار الثنائي", "التبرعم"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يُخفض الانقسام المنصف عدد الكروموسومات إلى النصف لتكوين الجاميتات.",
                topic = "الانقسام الخلوي"
            ),
            QuestionItem(
                text = "أين تحدث عملية البناء الضوئي في الخلية النباتية؟",
                options = listOf("البلاستيدات الخضراء", "النواة", "الشبكة الإندوبلازمية", "الغشاء البلازمي"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تحتوي البلاستيدات الخضراء على صبغة الكلوروفيل التي تمتص الطاقة الضوئية.",
                topic = "البناء الضوئي"
            ),
            // MEDIUM
            QuestionItem(
                text = "ما فصيلة دم الشخص الذي يُعد مستقبلاً عاماً لجميع فصائل الدم في نظام ABO؟",
                options = listOf("AB", "O", "A", "B"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يمتلك صاحب الفصيلة AB مولدات ضد A وB ولا يحتوي مصله على أجسام مضادة ضدهما.",
                topic = "المناعة والدم"
            ),
            QuestionItem(
                text = "ما العملية التي يتم فيها بناء جزيء mRNA اعتماداً على قالب DNA؟",
                options = listOf("النسخ (Transcription)", "الترجمة (Translation)", "التضاعف (Replication)", "الطفرة"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يحدث النسخ داخل النواة لبناء RNA الرسول من أحد سلسلتي DNA.",
                topic = "الوراثة الجزيئية"
            ),
            QuestionItem(
                text = "ما النسبة الظاهرية المتوقعة عند تلقيح نباتين هجينين (Tt × Tt) في صفة سيادة تامة؟",
                options = listOf("3 سائد : 1 متنحٍ", "1 سائد : 1 متنحٍ", "الجميع متنحٍ", "2 سائد : 2 متنحٍ"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الطرز الجينية تكون 1 TT : 2 Tt : 1 tt، فتكون النسبة الظاهرية 3 : 1.",
                topic = "الوراثة المندلية"
            ),
            QuestionItem(
                text = "أي الأجزاء الآتية في العصبون ينقل السيال العصبي بعيداً عن جسم الخلية؟",
                options = listOf("المحور العصبي", "الزوائد الشجيرية", "النواة", "الميتوكندريا"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "تستقبل الزوائد الشجيرية التنبيهات بينما ينقل المحور العصبي السيال نحو النهايات العصبية.",
                topic = "الجهاز العصبي"
            ),
            QuestionItem(
                text = "في أي مرحلة من التنفس الخلوي الهوائي تحدث عملية التحلل السكري؟",
                options = listOf("السيتوسول (السيتوبلازم)", "حشوة الميتوكندريا", "النواة", "الأعراف"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يحدث التحلل السكري في السيتوسول ولا يحتاج إلى الأكسجين.",
                topic = "التنفس الخلوي"
            ),
            QuestionItem(
                text = "ما وظيفة الإنزيمات في التفاعلات الحيوية؟",
                options = listOf("تسريع التفاعلات الحيوية بخفض طاقة التنشيط", "إيقاف التفاعلات نهائياً", "تحويل البروتين لماء", "رفع درجة حرارة الجسم"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الإنزيمات عوامل مساعدة حيوية بروتينية تسرّع التفاعلات دون أن تُستهلك.",
                topic = "الإنزيمات"
            ),
            // HARD
            QuestionItem(
                text = "ما سبب حدوث جهد الفعل عند وصول التنبيه للعتبة في العصبون؟",
                options = listOf("فتح قنوات أيونات الصوديوم ودخول +Na للداخل", "خروج +Na للخارج", "توقف مضخة الصوديوم نهائياً", "إغلاق جميع القنوات"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "انفتاح قنوات +Na المبوبة كهربائياً يسبب إزالة الاستقطاب وارتفاع الجهد بسرعة.",
                topic = "الجهاز العصبي"
            ),
            QuestionItem(
                text = "أي من خلايا المناعة تتمايز إلى خلايا بلازمية منتجة للأجسام المضادة؟",
                options = listOf("الخلايا البائية (B cells)", "الخلايا التائية القاتلة", "الخلايا القاعدية", "كرات الدم الحمراء"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "تُعد الخلايا البائية مسؤولة عن المناعة السائلة بإنتاج الأجسام المضادة عند تنشيطها.",
                topic = "الجهاز المناعي"
            ),
            QuestionItem(
                text = "ما الدور الأساسي لإنزيمات القطع المحدد في تكنولوجيا الجينات؟",
                options = listOf("قطع جزيء DNA عند تسلسلات نيوكلوتيدية محددة", "بناء الدهون في الخلية", "تدمير البلاستيدات", "ربط السكريات"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "تعمل إنزيمات القطع المحدد كمقصات جزيئية لقص DNA عند مواقع تعرف خاصة.",
                topic = "تكنولوجيا الجينات"
            ),
            QuestionItem(
                text = "ما الاسم العلمي لظاهرة تبادل أجزاء من الكروماتيدات غير الشقيقة في الطور التمهيدي الأول؟",
                options = listOf("العبور الجيني", "التضاعف", "إزالة الاستقطاب", "النسخ العكسي"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "يسهم العبور الجيني في التنوع الوراثي للأفراد الناتجة عن التكاثر الجنسي.",
                topic = "الانقسام الخلوي"
            ),
            QuestionItem(
                text = "ما عدد الكودونات التي تشكل الشيفرة الوراثية لكل حمض أميني واحد في mRNA؟",
                options = listOf("كودون واحد (3 نيوكليوتيدات)", "نيوكليوتيد واحد", "6 نيوكليوتيدات", "10 نيوكليوتيدات"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "كل كودون يتكون من ثلاث قواعد نيتروجينية متتالية يشفّر حمضاً أمينياً واحداً أو إشارة بدء/توقف.",
                topic = "الوراثة الجزيئية"
            ),
            QuestionItem(
                text = "أي الأوعية الدموية ينقل الدم الغني بالأكسجين من الرئتين إلى القلب؟",
                options = listOf("الأوردة الرئوية", "الشريان الرئوي", "الوريد الأجوف العلوي", "الشريان الكلوي"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الأوردة الرئوية الأربعة هي الأوردة الوحيدة التي تحمل دماً مؤكسجاً وتعيده إلى الأذين الأيسر.",
                topic = "جهاز الدوران"
            ),
            QuestionItem(
                text = "ما المقصود بالصفة المتأثرة بالجنس مثل الصلع المبكر عند الإنسان؟",
                options = listOf("صفة جينها على كروموسوم جسمي ويتأثر تعبيرها بالهرمونات الجنسية", "صفة توجد فقط على الكروموسوم Y", "صفة لا تورث إطلاقاً", "صفة تظهر عند الإناث فقط"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "يختلف سلوك الأليل سائداً أو متنحياً بين الذكور والإناث بسبب اختلاف مستوى الهرمونات الجنسية.",
                topic = "الوراثة"
            ),
            QuestionItem(
                text = "ما الغاز الناتج عن التفاعلات الضوئية في البناء الضوئي؟",
                options = listOf("الأكسجين (O₂)", "ثاني أكسيد الكربون", "النيتروجين", "الميثان"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يُتحلل الماء ضوئياً في الأغشية الداخلية (الثايلاكويد) مما يطلق غاز الأكسجين.",
                topic = "البناء الضوئي"
            )
        )
    )

    val english = SubjectBank(
        id = "english",
        displayName = "اللغة الإنجليزية",
        aliases = listOf("اللغة الانجليزية", "اللغة الإنجليزية", "انجليزي", "إنجليزي", "english", "الانجليزية", "الإنجليزية"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "Choose the correct answer: She usually ____ to school by bus.",
                options = listOf("goes", "go", "going", "gone"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "نستخدم المضارع البسيط مع الدلالة الزمنية usually، ومع الفاعل المفرد She نضيف -es للفعل.",
                topic = "Present Simple"
            ),
            QuestionItem(
                text = "Choose the correct answer: They ____ football yesterday afternoon.",
                options = listOf("played", "play", "have played", "will play"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "كلمة yesterday تدل على الماضي البسيط، لذا نختار التصريف الثاني played.",
                topic = "Past Simple"
            ),
            QuestionItem(
                text = "Choose the correct answer: I am looking forward to ____ you soon.",
                options = listOf("seeing", "see", "saw", "seen"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "بعد التعبير look forward to يأتي اسم مصدر (V-ing).",
                topic = "Gerunds"
            ),
            QuestionItem(
                text = "Choose the correct answer: Look! It ____ outside right now.",
                options = listOf("is raining", "rains", "rained", "rain"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "التعبير Look! و right now يدلان على المضارع المستمر.",
                topic = "Present Continuous"
            ),
            QuestionItem(
                text = "Choose the synonym of the word 'important':",
                options = listOf("essential", "tiny", "ordinary", "weak"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "كلمة essential تعني أساسي/مهم وهي مرادف مباشر لـ important.",
                topic = "Vocabulary"
            ),
            QuestionItem(
                text = "Choose the correct preposition: He is very good ____ mathematics.",
                options = listOf("at", "in", "on", "for"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "الصفة good تتبع دائماً بحرف الجر at عند الحديث عن مهارة أو مادة دراسية.",
                topic = "Prepositions"
            ),
            // MEDIUM
            QuestionItem(
                text = "Passive voice: 'The teacher explained the lesson clearly.' → The lesson ____ clearly.",
                options = listOf("was explained", "is explained", "explained", "were explained"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الجملة الأصلية في الماضي البسيط والمفعول به مفرد (the lesson)، فنستخدم was + V3.",
                topic = "Passive Voice"
            ),
            QuestionItem(
                text = "Relative clause: The doctor ____ treated my brother is very skilled.",
                options = listOf("who", "which", "where", "whose"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "نستخدم ضمير الوصل who للإشارة إلى الفاعل العاقل (The doctor).",
                topic = "Relative Clauses"
            ),
            QuestionItem(
                text = "Conditionals: If I ____ enough money, I would buy a new laptop.",
                options = listOf("had", "have", "will have", "has"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "هذه الحالة الشرطية الثانية (would + V1)، لذا نستخدم الماضي البسيط had في فعل الشرط.",
                topic = "Conditionals"
            ),
            QuestionItem(
                text = "Choose the correct answer: By the time we arrived, the train ____.",
                options = listOf("had left", "left", "leaves", "is leaving"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "مع By the time + ماضٍ بسيط نستخدم الماضي التام (had + V3) للحدث الأسبق.",
                topic = "Past Perfect"
            ),
            QuestionItem(
                text = "Reported speech: 'I am busy now,' Ali said. → Ali said that he ____ busy then.",
                options = listOf("was", "is", "has been", "will be"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "في الكلام المنقول يتحول المضارع البسيط (am) إلى الماضي البسيط (was).",
                topic = "Reported Speech"
            ),
            QuestionItem(
                text = "Choose the correct answer: She ____ in Amman since 2019.",
                options = listOf("has lived", "lived", "lives", "will live"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "كلمة since تدل على حدث بدأ في الماضي ومستمر حتى الآن، فنستخدم المضارع التام.",
                topic = "Present Perfect"
            ),
            // HARD
            QuestionItem(
                text = "Choose the correct answer: Not only ____ the exam, but she also got the highest mark.",
                options = listOf("did she pass", "she passed", "she did pass", "has passed she"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "عند بدء الجملة بـ Not only يحدث قلب للفعل المساعد مع الفاعل (Inversion).",
                topic = "Inversion"
            ),
            QuestionItem(
                text = "Third conditional: If they had studied harder, they ____ the test.",
                options = listOf("would have passed", "would pass", "will pass", "passed"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "الحالة الشرطية الثالثة (had + V3) تقابلها في جواب الشرط would have + V3.",
                topic = "Conditionals"
            ),
            QuestionItem(
                text = "Causative: I had my car ____ yesterday at the garage.",
                options = listOf("repaired", "repair", "repairing", "repairs"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "في صيغة السببية (have + object + V3) نستخدم التصريف الثالث repaired.",
                topic = "Causative"
            ),
            QuestionItem(
                text = "Choose the correct answer: I wish I ____ harder for last week's exam.",
                options = listOf("had studied", "study", "will study", "am studying"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "للتمني والندم على حدث في الماضي نستخدم I wish + had + V3.",
                topic = "Wishes"
            ),
            QuestionItem(
                text = "Choose the correct answer: By next June, we ____ our Tawjihi exams.",
                options = listOf("will have finished", "finish", "finished", "are finishing"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "مع By + زمن مستقبلي نستخدم المستقبل التام (will have + V3).",
                topic = "Future Perfect"
            ),
            QuestionItem(
                text = "Used to: My father ____ walk to work, but now he drives.",
                options = listOf("used to", "is used to", "use to", "was used to"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "used to + مصدر تعبّر عن عادة كانت في الماضي وتغيرت في الحاضر.",
                topic = "Used to"
            ),
            QuestionItem(
                text = "Choose the correct word: The ____ of renewable energy helps reduce pollution.",
                options = listOf("use", "usingly", "useful", "used"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الموقع بعد أداة التعريف The وقبل of يتطلب اسماً (noun) وهو use.",
                topic = "Derivation"
            ),
            QuestionItem(
                text = "Choose the correct answer: You ____ wear a seatbelt while driving; it is the law.",
                options = listOf("must", "don't have to", "might not", "couldn't"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "نستخدم must للتعبير عن الإلزام القوي أو القانون.",
                topic = "Modal Verbs"
            )
        )
    )

    val computer = SubjectBank(
        id = "computer",
        displayName = "الحاسوب",
        aliases = listOf("الحاسوب", "علوم الحاسوب", "حاسوب", "برمجة", "تكنولوجيا", "انظمة العد"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "ما أساس النظام الثنائي المستخدم في عمل الحاسوب؟",
                options = listOf("2", "8", "10", "16"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يستخدم النظام الثنائي رمزين فقط هما 0 و1، لذا أساسه يساوي 2.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "ما قيمة العدد الثنائي (1010)₂ بالنظام العشري؟",
                options = listOf("10", "8", "12", "5"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "1010₂ = 1×8 + 0×4 + 1×2 + 0×1 = 10.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "أي بوابة منطقية تعطي مخرجاً (1) فقط إذا كانت جميع مداخلها (1)؟",
                options = listOf("AND", "OR", "NOT", "XOR"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "بوابة الضرب المنطقي AND تعطي 1 فقط عندما تكون كافة المدخلات 1.",
                topic = "البوابات المنطقية"
            ),
            QuestionItem(
                text = "ما اختصار ذاكرة الوصول العشوائي المتطايرة في الحاسوب؟",
                options = listOf("RAM", "ROM", "CPU", "SSD"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "RAM هي ذاكرة متطايرة تفقد بياناتها عند انقطاع التيار الكهربائي.",
                topic = "مكونات الحاسوب"
            ),
            QuestionItem(
                text = "ما الهدف الرئيس من التشفير في أمن المعلومات؟",
                options = listOf("حماية سرية البيانات ومنع قراءتها من غير المصرح لهم", "تسريع الطابعة", "حذف الصور تلقائياً", "تقليل حجم الشاشة"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يحول التشفير النص الواضح إلى نص مشفر لا يُقرأ إلا بالمفتاح المناسب.",
                topic = "أمن المعلومات"
            ),
            QuestionItem(
                text = "أي وحدة في المعالج تنفذ العمليات الحسابية والمنطقية؟",
                options = listOf("وحدة الحساب والمنطق (ALU)", "لوحة المفاتيح", "ذاكرة القراءة ROM", "الشاشة"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تقوم ALU بإجراء عمليات الجمع والطرح والمقارنات المنطقية.",
                topic = "مكونات الحاسوب"
            ),
            // MEDIUM
            QuestionItem(
                text = "ما المكافئ الثنائي للعدد العشري (13)₁₀ ؟",
                options = listOf("1101", "1011", "1110", "1001"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "13 = 8 + 4 + 0 + 1 = (1101)₂.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "ما قيمة التعبير المنطقي: (1 AND 0) OR (NOT 0) ؟",
                options = listOf("1", "0", "غير معرف", "2"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "1 AND 0 = 0، و NOT 0 = 1، وبذلك 0 OR 1 = 1.",
                topic = "البوابات المنطقية"
            ),
            QuestionItem(
                text = "ما المقصود بالنظام الست عشري (Hexadecimal)؟",
                options = listOf("نظام أساسه 16 ويستخدم الأرقام 0-9 والأحرف A-F", "نظام أساسه 8", "نظام أساسه 2", "نظام من الأحرف فقط"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يمثل كل رمز ست عشري 4 بتات ثنائية، ويُستخدم لاختصار قراءة الأعداد الثنائية.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "في أمن المعلومات، ما المبدأ الذي يضمن عدم تعديل البيانات أثناء نقلها؟",
                options = listOf("السلامة (Integrity)", "السرية (Confidentiality)", "التوافر (Availability)", "التنسيق"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "مثلث أمن المعلومات يشمل السرية، والسلامة (منع العبث)، والتوافر (إتاحة الوصول).",
                topic = "أمن المعلومات"
            ),
            QuestionItem(
                text = "ما المقصود بمصطلح الخوارزمية (Algorithm)؟",
                options = listOf("مجموعة خطوات منطقية متسلسلة ومحددة لحل مشكلة معينة", "جهاز تخزين خارجي", "نوع من الفيروسات", "لغة تصميم مواقع"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "تمثل الخوارزمية خطة الحل المنطقية قبل كتابتها بأي لغة برمجة.",
                topic = "الخوارزميات"
            ),
            QuestionItem(
                text = "أي رمز يُمثّل الرقم العشري 15 في النظام الست عشري؟",
                options = listOf("F", "E", "D", "A"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "A=10، B=11، C=12، D=13، E=14، F=15.",
                topic = "أنظمة العد"
            ),
            // HARD
            QuestionItem(
                text = "ما ناتج البوابة المنطقية NAND عند المدخلين (A=1, B=1)؟",
                options = listOf("0", "1", "2", "غير محدد"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "NAND هي عكس AND: وبما أن 1 AND 1 = 1 فإن نفيها يساوي 0.",
                topic = "البوابات المنطقية"
            ),
            QuestionItem(
                text = "ما فرق التشفير غير المتماثل (المفتاح العام) عن التشفير المتماثل؟",
                options = listOf("يستخدم مفتاحين: عام للتشفير وخاص لفك التشفير", "يستخدم مفتاحاً واحداً للطرفين", "لا يستخدم مفاتيح أصلاً", "يُستخدم فقط للصور"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "التشفير غير المتماثل يزيد الأمان بتخصيص مفتاح عام متاح ومفتاح خاص سري.",
                topic = "التشفير"
            ),
            QuestionItem(
                text = "ما بنية البيانات التي تتبع مبدأ (الداخل أولاً يخرج أولاً - FIFO)؟",
                options = listOf("الطابور (Queue)", "المكدس (Stack)", "الشجرة الثنائية", "المصفوفة العشوائية"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "الطابور Queue يعمل بمبدأ FIFO بينما المكدس Stack يعمل بمبدأ LIFO.",
                topic = "هياكل البيانات"
            ),
            QuestionItem(
                text = "ما قيمة العدد الثماني (17)₈ بالنظام العشري؟",
                options = listOf("15", "17", "14", "9"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "1×8 + 7×1 = 8 + 7 = 15.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "ما نوع الهجوم الذي يخدع المستخدم برسائل مزيفة لسرقة كلمات مروره؟",
                options = listOf("التصيد الإلكتروني (Phishing)", "إعادة التشغيل", "النسخ الاحتياطي", "الضغط"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يعتمد التصيد الإلكتروني على انتحال جهات موثوقة لاستدراج المستخدم وإفشاء بياناته.",
                topic = "أمن المعلومات"
            ),
            QuestionItem(
                text = "ما دور المفتاح الأساسي (Primary Key) في جدول قواعد البيانات؟",
                options = listOf("تحديد كل سجل بشكل فريد ومنع التكرار والقيم الفارغة", "تلوين الجدول", "حذف قاعدة البيانات", "تشغيل الإنترنت"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يميز المفتاح الأساسي كل صف في الجدول ولا يُسمح أن يتكرر أو يكون NULL.",
                topic = "قواعد البيانات"
            ),
            QuestionItem(
                text = "ما ناتج الجمع الثنائي: 1011₂ + 0101₂ ؟",
                options = listOf("10000₂", "1111₂", "1010₂", "1100₂"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "11 + 5 = 16 عشري، وتمثيلها بالثنائي هو 10000₂.",
                topic = "أنظمة العد"
            ),
            QuestionItem(
                text = "ما المقصود بالذكاء الاصطناعي التوليدي أو تعلم الآلة؟",
                options = listOf("بناء أنظمة تتعلم الأنماط من البيانات لتحسين أدائها تلقائياً", "طباعة المستندات يدوياً", "فحص كابلات الكهرباء", "تخزين الملفات فقط"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تعلم الآلة فرع من الذكاء الاصطناعي يمكّن الأنظمة من التنبؤ واتخاذ القرار اعتماداً على البيانات.",
                topic = "الذكاء الاصطناعي"
            )
        )
    )
}
