package jo.examlink.app.data

object JordanBankPart2 {

    val math = SubjectBank(
        id = "math",
        displayName = "الرياضيات",
        aliases = listOf("الرياضيات", "رياضيات", "تفاضل وتكامل", "جبر", "احصاء", "إحصاء", "هندسة"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "ما مشتقة الاقتران f(x) = x^3 ؟",
                options = listOf("3x^2", "x^2", "3x", "x^4 / 4"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "بحسب قاعدة القوة: d/dx(x^n) = n·x^(n-1)، فتكون المشتقة 3x^2.",
                topic = "التفاضل"
            ),
            QuestionItem(
                text = "ما قيمة النهاية lim(x→2) (3x + 1) ؟",
                options = listOf("7", "6", "5", "8"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "بالتعويض المباشر: 3(2) + 1 = 7.",
                topic = "النهايات"
            ),
            QuestionItem(
                text = "ما ناتج التكامل غير المحدود ∫ 2x dx ؟",
                options = listOf("x^2 + C", "2x^2 + C", "2 + C", "x + C"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تكامل 2x يساوي 2·(x^2/2) + C = x^2 + C.",
                topic = "التكامل"
            ),
            QuestionItem(
                text = "إذا كان احتمال وقوع الحادث A هو 0.3، فما احتمال عدم وقوعه؟",
                options = listOf("0.7", "0.3", "0.5", "1.3"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "احتمال المتمم: P(A') = 1 - P(A) = 1 - 0.3 = 0.7.",
                topic = "الاحتمالات"
            ),
            QuestionItem(
                text = "ما قيمة log₁₀(1000) ؟",
                options = listOf("3", "2", "10", "100"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "بما أن 10^3 = 1000 فإن لوغاريتم 1000 للأساس 10 يساوي 3.",
                topic = "اللوغاريتمات"
            ),
            QuestionItem(
                text = "ما ميل المستقيم y = 5x - 4 ؟",
                options = listOf("5", "-4", "4", "1/5"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "في الصورة y = mx + b يمثل معامل x وهو 5 ميل المستقيم.",
                topic = "الهندسة التحليلية"
            ),
            // MEDIUM
            QuestionItem(
                text = "ما قيمة النهاية lim(x→3) (x^2 - 9) / (x - 3) ؟",
                options = listOf("6", "3", "0", "9"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "نحلل البسط فرقاً بين مربعين: (x-3)(x+3)/(x-3) = x+3، وبالتعويض نحصل على 6.",
                topic = "النهايات"
            ),
            QuestionItem(
                text = "ما مشتقة الاقتران f(x) = sin(2x) ؟",
                options = listOf("2cos(2x)", "cos(2x)", "-2cos(2x)", "2sin(2x)"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "بحسب قاعدة السلسلة: مشتقة sin(u) هي cos(u)·u'، فتكون 2cos(2x).",
                topic = "التفاضل"
            ),
            QuestionItem(
                text = "ما قيمة التكامل المحدود ∫₀² 3x^2 dx ؟",
                options = listOf("8", "6", "12", "4"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "التكامل هو x^3 من 0 إلى 2، أي 2^3 - 0^3 = 8.",
                topic = "التكامل"
            ),
            QuestionItem(
                text = "ما الحد الخامس في المتتالية الحسابية: 2، 5، 8، ... ؟",
                options = listOf("14", "11", "17", "13"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الحد الأول a=2 والأساس d=3، إذن الحد الخامس = 2 + 4×3 = 14.",
                topic = "المتتاليات"
            ),
            QuestionItem(
                text = "إذا كان A و B حادثين متنافيين، وكان P(A)=0.4 و P(B)=0.2، فما P(A ∪ B) ؟",
                options = listOf("0.6", "0.08", "0.2", "0.8"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "للحوادث المتنافية يكون التقاطع صفراً، إذن P(A ∪ B) = 0.4 + 0.2 = 0.6.",
                topic = "الاحتمالات"
            ),
            QuestionItem(
                text = "ما قيمة محدد المصفوفة [[3, 2], [1, 4]] ؟",
                options = listOf("10", "14", "6", "12"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "المحدد = (3×4) - (2×1) = 12 - 2 = 10.",
                topic = "المصفوفات"
            ),
            QuestionItem(
                text = "ما مشتقة الاقتران f(x) = e^(3x) ؟",
                options = listOf("3e^(3x)", "e^(3x)", "3xe^(3x-1)", "e^(3x)/3"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "مشتقة e^u هي u'·e^u، لذا المشتقة 3e^(3x).",
                topic = "التفاضل"
            ),
            // HARD
            QuestionItem(
                text = "أين تقع النقطة الحرجة للاقتران f(x) = x^2 - 6x + 5 ؟",
                options = listOf("x = 3", "x = -3", "x = 6", "x = 1"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "نجعل المشتقة مساوية للصفر: 2x - 6 = 0 ⇒ x = 3.",
                topic = "تطبيقات التفاضل"
            ),
            QuestionItem(
                text = "ما قيمة التكامل ∫ (1/x) dx حيث x > 0 ؟",
                options = listOf("ln(x) + C", "-1/x^2 + C", "x + C", "e^x + C"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "المشتقة العكسية للاقتران 1/x على الفترة الموجبة هي اللوغاريتم الطبيعي ln(x) + C.",
                topic = "التكامل"
            ),
            QuestionItem(
                text = "ما عدد طرق ترتيب 4 كتب مختلفة على رف واحد؟",
                options = listOf("24", "16", "12", "8"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "عدد التباديل يساوي مضروب 4: 4! = 4×3×2×1 = 24.",
                topic = "التباديل والتوافيق"
            ),
            QuestionItem(
                text = "ما معادلة المماس لمنحنى y = x^2 عند النقطة (1, 1) ؟",
                options = listOf("y = 2x - 1", "y = x + 1", "y = 2x + 1", "y = x"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "الميل m = y'(1) = 2، وبالمعادلة y - 1 = 2(x - 1) نحصل على y = 2x - 1.",
                topic = "تطبيقات التفاضل"
            ),
            QuestionItem(
                text = "ما قيمة النهاية lim(x→0) sin(x) / x ؟",
                options = listOf("1", "0", "غير موجودة", "∞"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "هذه النهاية المثلثية القياسية تساوي 1 عند قياس الزاوية بالراديان.",
                topic = "النهايات"
            ),
            QuestionItem(
                text = "إذا كان الوسط الحسابي لخمس قيم هو 10، فما مجموع هذه القيم؟",
                options = listOf("50", "15", "2", "100"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "مجموع القيم = الوسط الحسابي × عددها = 10 × 5 = 50.",
                topic = "الإحصاء"
            ),
            QuestionItem(
                text = "ما قيمة التوافيق C(5, 2) ؟",
                options = listOf("10", "20", "25", "7"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "C(5,2) = 5! / (2! × 3!) = (5×4)/2 = 10.",
                topic = "التباديل والتوافيق"
            )
        )
    )

    val physics = SubjectBank(
        id = "physics",
        displayName = "الفيزياء",
        aliases = listOf("الفيزياء", "فيزياء", "علمي فيزياء", "كهرباء", "ميكانيكا"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "ما وحدة قياس القوة في النظام الدولي للوحدات؟",
                options = listOf("نيوتن (N)", "جول (J)", "واط (W)", "أمبير (A)"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تُقاس القوة بالنيوتن (kg·m/s²) بحسب القانون الثاني لنيوتن.",
                topic = "الميكانيكا"
            ),
            QuestionItem(
                text = "ما القانون الذي يربط بين الجهد الكهربائي والتيار والمقاومة؟",
                options = listOf("قانون أوم (V = I·R)", "قانون هوك", "قانون كولوم", "قانون فاراداي"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "ينص قانون أوم على أن الجهد يساوي حاصل ضرب التيار في المقاومة.",
                topic = "الكهرباء التيارية"
            ),
            QuestionItem(
                text = "ما وحدة قياس الطاقة الكهربائية والشغل؟",
                options = listOf("جول (J)", "نيوتن (N)", "فولت (V)", "تسلا (T)"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "الجول هو وحدة الشغل والطاقة في النظام الدولي.",
                topic = "الشغل والطاقة"
            ),
            QuestionItem(
                text = "ما وحدة قياس شدة المجال المغناطيسي (التدفق لكل وحدة مساحة)؟",
                options = listOf("تسلا (T)", "كولوم (C)", "أوم (Ω)", "هرتز (Hz)"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "يُقاس المجال المغناطيسي B بوحدة التسلا (Wb/m²).",
                topic = "المغناطيسية"
            ),
            QuestionItem(
                text = "ما مقدار تسارع الجاذبية الأرضية تقريباً بالقرب من سطح الأرض؟",
                options = listOf("9.8 m/s²", "3.0×10⁸ m/s", "6.67×10⁻¹¹", "1.6×10⁻¹⁹"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "قيمة تسارع السقوط الحر قريباً من سطح الأرض نحو 9.8 م/ث².",
                topic = "الميكانيكا"
            ),
            QuestionItem(
                text = "أي كمية من الآتي تعد كمية متجهة؟",
                options = listOf("السرعة المتجهة", "الكتلة", "درجة الحرارة", "الزمن"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "السرعة المتجهة تحدد بمقدار واتجاه معاً، بخلاف الكتلة والحرارة والزمن.",
                topic = "المتجهات"
            ),
            // MEDIUM
            QuestionItem(
                text = "ما المقاومة المكافئة لمقاومتين 6Ω و 6Ω موصولتين على التوازي؟",
                options = listOf("3Ω", "12Ω", "6Ω", "36Ω"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "في التوصيل على التوازي: 1/R = 1/6 + 1/6 = 2/6 ⇒ R = 3Ω.",
                topic = "الكهرباء التيارية"
            ),
            QuestionItem(
                text = "إذا تضاعفت المسافة بين شحنتين نقطيتين، كيف تتغير القوة الكهربائية بينهما؟",
                options = listOf("تقل إلى الربع", "تتضاعف مرتين", "تقل إلى النصف", "تبقى ثابتة"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "بحسب قانون كولوم تتناسب القوة عكسياً مع مربع المسافة، فمضاعفة r تجعلها 1/4.",
                topic = "الكهرباء السكونية"
            ),
            QuestionItem(
                text = "ما الزخم الخطي لجسم كتلته 4 kg يتحرك بسرعة 5 m/s ؟",
                options = listOf("20 kg·m/s", "9 kg·m/s", "1.25 kg·m/s", "100 kg·m/s"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "الزخم الخطي p = m·v = 4 × 5 = 20 kg·m/s.",
                topic = "الزخم الخطي"
            ),
            QuestionItem(
                text = "ما الطاقة الحركية لجسم كتلته 2 kg وسرعته 3 m/s ؟",
                options = listOf("9 J", "6 J", "18 J", "3 J"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "KE = 1/2 m v² = 0.5 × 2 × 9 = 9 جول.",
                topic = "الشغل والطاقة"
            ),
            QuestionItem(
                text = "ماذا يحدث عند سقوط ضوء تردده أقل من تردد العتبة على سطح فلز؟",
                options = listOf("لا تتحرر أي إلكترونات مهما زادت شدة الضوء", "تتحرر إلكترونات بطاقة عالية", "ينصهر الفلز", "يتضاعف التيار"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "في الظاهرة الكهروضوئية يجب أن يكون تردد الضوء مساوياً أو أكبر من تردد العتبة لتحرير الإلكترونات.",
                topic = "الفيزياء الحديثة"
            ),
            QuestionItem(
                text = "على ماذا ينص قانون لنز في الحث الكهرومغناطيسي؟",
                options = listOf("يُولَّد التيار الحثي بحيث يقاوم التغير في التدفق المغناطيسي المسبب له", "القوة المغناطيسية صفر دائماً", "الجهد يساوي المقاومة", "الكتلة تتحول لشحنة"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يمثل قانون لنز حفظ الطاقة ويحدد اتجاه التيار الحثي ليقاوم التغير المسبب له.",
                topic = "الحث الكهرومغناطيسي"
            ),
            // HARD
            QuestionItem(
                text = "ما مواسعة مكثف شحنته 40 μC وفرق الجهد بين لوحيه 10 V ؟",
                options = listOf("4 μF", "400 μF", "0.25 μF", "50 μF"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "المواسعة C = Q / V = 40 / 10 = 4 μF.",
                topic = "المواسعات"
            ),
            QuestionItem(
                text = "أي مما يأتي يصف انتقال شعاع ضوئي من الهواء إلى الزجاج؟",
                options = listOf("تقل سرعته ويقل طوله الموجي ويبقى تردده ثابتاً", "يزداد تردده وتقل سرعته", "يبقى طوله الموجي ثابتاً وتزداد سرعته", "تنعدم طاقته"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "عند انتقال الضوء لوسط أعلى معامل انكسار، يبقى التردد ثابتاً بينما تقل السرعة والطول الموجي.",
                topic = "الأمواج والبصريات"
            ),
            QuestionItem(
                text = "ما القوة المغناطيسية المؤثرة في شحنة متحركة بموازاة خطوط مجال مغناطيسي منتظم؟",
                options = listOf("صفر", "قيمة عظمى", "نصف القيمة العظمى", "لا نهائية"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "بما أن F = qvB sin(θ) وعند الموازاة θ=0 أو 180، فإن sin(θ)=0 فتكون القوة صفراً.",
                topic = "المغناطيسية"
            ),
            QuestionItem(
                text = "ما مقدار القدرة الكهربائية المستهلكة في جهاز يعمل على 220V ويمر فيه تيار 2A؟",
                options = listOf("440 W", "110 W", "222 W", "880 W"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "القدرة P = V × I = 220 × 2 = 440 واط.",
                topic = "الكهرباء التيارية"
            ),
            QuestionItem(
                text = "في نواة الذرة، أي القوى الآتية مسؤولة عن تماسك البروتونات رغم تنافرها الكهربائي؟",
                options = listOf("القوة النووية القوية", "قوة الجاذبية فقط", "القوة الكهربائية", "الاحتكاك"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "القوة النووية القوية قصيرة المدى لكنها تفوق التنافر الكهربائي داخل النواة فتُبقيها متماسكة.",
                topic = "الفيزياء النووية"
            ),
            QuestionItem(
                text = "أي قاعدة تُستخدم لتحديد اتجاه القوة المغناطيسية المؤثرة في سلك يحمل تياراً؟",
                options = listOf("قاعدة اليد اليمنى", "قانون أوم", "معادلة برنولي", "قانون بويل"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تُستخدم قاعدة اليد اليمنى لتحديد اتجاه القوة المغناطيسية على موصل أو شحنة متحركة.",
                topic = "المغناطيسية"
            ),
            QuestionItem(
                text = "ماذا يعني حفظ الزخم الخطي لنظام معزول؟",
                options = listOf("مجموع الزخم قبل التصادم يساوي مجموعه بعد التصادم", "الطاقة تساوي صفراً", "السرعة ثابتة لكل جسم وحده", "الكتل تتضاعف"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "في غياب قوى خارجية محصلة يبقى الزخم الكلي للنظام ثابتاً.",
                topic = "الزخم الخطي"
            ),
            QuestionItem(
                text = "ما العلاقة بين طاقة الفوتون (E) وتردده (f)؟",
                options = listOf("E = h·f", "E = m·f", "E = f / h", "E = h / f²"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "بحسب علاقة بلانك تتناسب طاقة الفوتون طردياً مع تردده عبر ثابت بلانك h.",
                topic = "الفيزياء الحديثة"
            )
        )
    )

    val chemistry = SubjectBank(
        id = "chemistry",
        displayName = "الكيمياء",
        aliases = listOf("الكيمياء", "كيمياء", "عضوية", "حموض وقواعد"),
        questions = listOf(
            // EASY
            QuestionItem(
                text = "ما قيمة الرقم الهيدروجيني (pH) للمحلول المتعادل عند درجة 25°C؟",
                options = listOf("7", "0", "14", "1"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "المحلول المتعادل مثل الماء النقي عند 25°C يمتلك pH = 7.",
                topic = "الحموض والقواعد"
            ),
            QuestionItem(
                text = "ماذا يحدث للذرة أو الأيون أثناء عملية التأكسد؟",
                options = listOf("فقدان إلكترونات وزيادة عدد التأكسد", "كسب إلكترونات", "نقصان عدد التأكسد", "فقدان بروتونات"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "التأكسد هو فقدان الإلكترونات مما يؤدي إلى زيادة عدد التأكسد.",
                topic = "التأكسد والاختزال"
            ),
            QuestionItem(
                text = "أي مما يأتي يُعد من الحموض القوية؟",
                options = listOf("HCl", "CH₃COOH", "NH₃", "NaOH"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "حمض الهيدروكلوريك HCl يتأين كلياً في الماء، فهو حمض قوي.",
                topic = "الحموض والقواعد"
            ),
            QuestionItem(
                text = "ما الصيغة العامة للألكانات؟",
                options = listOf("CₙH₂ₙ₊₂", "CₙH₂ₙ", "CₙH₂ₙ₋₂", "CₙHₙ"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "الألكانات هيدروكربونات مشبعة ذات روابط أحادية وصيغتها العامة CₙH₂ₙ₊₂.",
                topic = "الكيمياء العضوية"
            ),
            QuestionItem(
                text = "ما المجموعة الوظيفية في الكحولات؟",
                options = listOf("مجموعة الهيدروكسيل (-OH)", "مجموعة الكربوكسيل (-COOH)", "مجموعة الأمين (-NH₂)", "مجموعة الألدهيد (-CHO)"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تتميز الكحولات بوجود مجموعة الهيدروكسيل -OH مرتبطة بكربون مشبع.",
                topic = "الكيمياء العضوية"
            ),
            QuestionItem(
                text = "ما عدد المولات في 22.4 L من غاز مثالي عند الظروف المعيارية STP؟",
                options = listOf("1 مول", "2 مول", "0.5 مول", "22.4 مول"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "الحجم المولي لأي غاز مثالي عند STP يساوي 22.4 لتر/مول.",
                topic = "الغازات والحسابات"
            ),
            // MEDIUM
            QuestionItem(
                text = "بحسب مفهوم برونستد-لوري، ما هي القاعدة؟",
                options = listOf("مادة تستقبل البروتون (+H)", "مادة تمنح البروتون (+H)", "مادة تفقد إلكتروناً فقط", "ملح متعادل"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "عرّف برونستد ولوري الحمض بمانح البروتون والقاعدة بمستقبل البروتون.",
                topic = "الحموض والقواعد"
            ),
            QuestionItem(
                text = "ماذا يحدث لسرعة التفاعل الكيميائي عادة عند إضافة عامل مساعد (حفّاز)؟",
                options = listOf("تزداد بسبب خفض طاقة التنشيط", "تقل لأن التفاعل يتوقف", "لا تتغير أبداً", "يغيّر حرارة التفاعل ΔH"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يمهد العامل المساعد مساراً بديلاً ذا طاقة تنشيط أقل دون أن يستهلك أو يغير ΔH.",
                topic = "سرعة التفاعل"
            ),
            QuestionItem(
                text = "في الخلية الغلفانية، في أي قطب تحدث عملية الاختزال؟",
                options = listOf("المهبط (الكاثود)", "المصعد (الأنود)", "القنطرة الملحية", "السلك الخارجي"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يحدث التأكسد عند المصعد والاختزال عند المهبط في جميع الخلايا الكهروكيميائية.",
                topic = "الكيمياء الكهربائية"
            ),
            QuestionItem(
                text = "ما عدد تأكسد الأكسجين في معظم مركباته (مثل H₂O و CO₂)؟",
                options = listOf("-2", "+2", "-1", "0"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "عدد تأكسد الأكسجين هو -2 غالباً باستثناء فوق الأكاسيد وبعض المركبات مثل OF₂.",
                topic = "التأكسد والاختزال"
            ),
            QuestionItem(
                text = "ما ناتج أكسدة الكحول الأولي باستخدام عامل مؤكسد قوي؟",
                options = listOf("حمض كربوكسيلي", "ألكان", "كيتون", "إيثر"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "يتأكسد الكحول الأولي أولاً إلى ألدهيد ثم يستمر التأكسد إلى حمض كربوكسيلي.",
                topic = "الكيمياء العضوية"
            ),
            QuestionItem(
                text = "ما وظيفة القنطرة الملحية في الخلية الغلفانية؟",
                options = listOf("حفظ التعادل الكهربائي وإكمال الدارة الداخلية", "منع مرور الأيونات", "إنتاج الطاقة الحرارية", "رفع جهد البطارية للصفر"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "تسمح القنطرة الملحية بانتقال الأيونات لمعادلة الشحنات في نصفي الخلية.",
                topic = "الكيمياء الكهربائية"
            ),
            // HARD
            QuestionItem(
                text = "ما قيمة pH لمحلول حمض قوي أحادي البروتون تركيزه 0.01 M ؟",
                options = listOf("2", "12", "1", "0.01"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "[H₃O⁺] = 10⁻² M، إذن pH = -log(10⁻²) = 2.",
                topic = "الحموض والقواعد"
            ),
            QuestionItem(
                text = "عند زيادة الضغط في تفاعل غازي متزن، نحو أي جهة ينزاح الاتزان حسب مبدأ لوشاتلييه؟",
                options = listOf("نحو عدد المولات الغازية الأقل", "نحو عدد المولات الغازية الأكبر", "لا يتأثر أبداً", "نحو المواد الصلبة فقط"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "ينزاح موضع الاتزان لتقليل أثر الزيادة في الضغط، أي باتجاه الجهة الأقل عدداً في المولات الغازية.",
                topic = "الاتزان الكيميائي"
            ),
            QuestionItem(
                text = "أي مما يأتي يُنتج إستراً عند تفاعله مع كحول بوجود حمض؟",
                options = listOf("حمض كربوكسيلي", "ألكان", "أمين", "ألدهيد"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "تفاعل الأسترة يتم بين حمض كربوكسيلي وكحول في وسط حمضي لإنتاج إستر وماء.",
                topic = "الكيمياء العضوية"
            ),
            QuestionItem(
                text = "ما رتبة التفاعل إذا تضاعفت السرعة 4 مرات عند مضاعفة تركيز المتفاعل مرتين؟",
                options = listOf("الرتبة الثانية", "الرتبة الأولى", "الرتبة الصفرية", "الرتبة الثالثة"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "بما أن 2ⁿ = 4 فإن n = 2، لذا التفاعل من الرتبة الثانية.",
                topic = "سرعة التفاعل"
            ),
            QuestionItem(
                text = "ما نوع الرابطة المتكونة بين ذرتين تتشاركان في زوج من الإلكترونات؟",
                options = listOf("رابطة تساهمية", "رابطة أيونية", "رابطة فلزية", "رابطة هيدروجينية"),
                correctIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "تقوم الرابطة التساهمية على التشارك بزوج أو أكثر من الإلكترونات بين ذرتين.",
                topic = "الروابط الكيميائية"
            ),
            QuestionItem(
                text = "ماذا يسمى المحلول الذي يقاوم التغير في قيمة pH عند إضافة كميات قليلة من حمض أو قاعدة؟",
                options = listOf("المحلول المنظم", "المحلول المشبع", "المحلول القياسي", "الراسب"),
                correctIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "يتكون المحلول المنظم عادة من حمض ضعيف وملحه القاعدي أو قاعدة ضعيفة وملحها الحمضي.",
                topic = "الحموض والقواعد"
            ),
            QuestionItem(
                text = "أي قاعدة تُستعمل لكتابة اسم الألكين تبعاً لنظام IUPAC؟",
                options = listOf("ترقيم السلسلة من الطرف الأقرب للرابطة الثنائية", "ترقيم السلسلة من اليمين دائماً", "تجاهل الرابطة الثنائية", "استخدام لاحقة -ان"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "تُعطى الرابطة الثنائية أقل رقم ممكن وتُضاف اللاحقة «-ين».",
                topic = "الكيمياء العضوية"
            ),
            QuestionItem(
                text = "ما العامل المختزل في تفاعل تأكسد واختزال؟",
                options = listOf("المادة التي تتأكسد وتمنح الإلكترونات", "المادة التي تُختزل", "العامل المساعد", "الماء المقطر دائماً"),
                correctIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "العامل المختزل يسبب اختزال غيره وذلك بفقدانه للإلكترونات (أي هو يتأكسد).",
                topic = "التأكسد والاختزال"
            )
        )
    )
}
