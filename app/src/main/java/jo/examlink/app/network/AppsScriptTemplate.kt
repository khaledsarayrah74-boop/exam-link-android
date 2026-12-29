package jo.examlink.app.network

object AppsScriptTemplate {
    const val SCRIPT_URL_HOME = "https://script.google.com/home/start"

    val CODE_GS: String = """
/**
 * جسر مجاني لإنشاء امتحانات Google Forms تلقائياً مع التصحيح الفوري والنقاط والشرح
 * متوافق مع تطبيق «رابط الامتحان»
 *
 * خطوات التفعيل (مرة واحدة فقط):
 * 1. افتح https://script.google.com وأنشئ مشروعاً جديداً.
 * 2. الصق هذا الكود مكان الكود الموجود واضغط حفظ.
 * 3. اضغط Deploy (نشر) > New deployment (نشر جديد) > Web app (تطبيق ويب).
 * 4. Execute as: Me (أنا) | Who has access: Anyone (أي شخص).
 * 5. وافق على الصلاحيات، وانسخ رابط Web app الذي ينتهي بـ /exec والصقه في التطبيق.
 */

function doGet(e) {
  return jsonResponse({
    ok: true,
    service: "ExamLinkBridge",
    version: "1.0",
    message: "الجسر متصل وجاهز لإنشاء امتحانات Google Forms."
  });
}

function doPost(e) {
  try {
    if (!e || !e.postData || !e.postData.contents) {
      return jsonResponse({
        ok: false,
        error: "لم تصل بيانات الامتحان إلى السكربت."
      });
    }

    var payload = JSON.parse(e.postData.contents);
    var title = String(payload.title || "امتحان جديد").trim();
    var description = String(payload.description || "").trim();
    var questions = Array.isArray(payload.questions) ? payload.questions : [];
    var pageCount = parseInt(payload.pageCount, 10) || 1;
    var includeStudentName = payload.includeStudentName !== false;

    if (questions.length === 0) {
      return jsonResponse({
        ok: false,
        error: "قائمة الأسئلة فارغة."
      });
    }

    pageCount = Math.max(1, Math.min(pageCount, questions.length, 10));

    var form = FormApp.create(title);
    form.setTitle(title);
    if (description) {
      form.setDescription(description);
    }

    // تفعيل وضع الاختبار والتصحيح التلقائي
    form.setIsQuiz(true);
    try { form.setCollectEmail(false); } catch (err) {}
    try { form.setProgressBar(pageCount > 1); } catch (err) {}
    try { form.setShowLinkToRespondAgain(true); } catch (err) {}
    try { form.setAllowResponseEdits(false); } catch (err) {}
    try {
      form.setConfirmationMessage(
        "تم تسليم إجاباتك بنجاح. اضغط على «عرض النتيجة» للاطلاع على علامتك والتصحيح والشرح الفوري."
      );
    } catch (err) {}

    if (includeStudentName) {
      form.addTextItem()
        .setTitle("الاسم الكامل للطالب (اختياري)")
        .setRequired(false);
    }

    var perPage = Math.ceil(questions.length / pageCount);
    var totalPoints = 0;

    for (var i = 0; i < questions.length; i++) {
      var pageIndex = Math.floor(i / perPage);
      if (i === 0 && pageCount > 1) {
        form.addSectionHeaderItem()
          .setTitle("الصفحة 1 من " + pageCount);
      } else if (i > 0 && i % perPage === 0) {
        var currentPage = pageIndex + 1;
        form.addPageBreakItem()
          .setTitle("الصفحة " + currentPage + " من " + pageCount)
          .setHelpText("تابع الإجابة عن أسئلة هذه الصفحة.");
      }

      var q = questions[i];
      var qText = String(q.text || ("سؤال " + (i + 1))).trim();
      var options = Array.isArray(q.options) ? q.options : [];
      var correctIndex = parseInt(q.correctIndex, 10);
      var points = parseInt(q.points, 10) || 1;
      var explanation = String(q.explanation || "").trim();

      if (options.length < 2) {
        continue;
      }
      if (isNaN(correctIndex) || correctIndex < 0 || correctIndex >= options.length) {
        correctIndex = 0;
      }

      var item = form.addMultipleChoiceItem();
      item.setTitle((i + 1) + ". " + qText);
      if (q.topic) {
        item.setHelpText("المحور: " + String(q.topic));
      }
      item.setRequired(true);
      item.setPoints(points);

      var choices = options.map(function(opt, idx) {
        return item.createChoice(String(opt), idx === correctIndex);
      });
      item.setChoices(choices);

      if (explanation) {
        var correctFeedback = FormApp.createFeedback()
          .setText("إجابة صحيحة. " + explanation)
          .build();
        var incorrectFeedback = FormApp.createFeedback()
          .setText("الإجابة الصحيحة: " + String(options[correctIndex]) + ". " + explanation)
          .build();
        item.setFeedbackForCorrect(correctFeedback);
        item.setFeedbackForIncorrect(incorrectFeedback);
      }

      totalPoints += points;
    }

    return jsonResponse({
      ok: true,
      formId: form.getId(),
      formUrl: form.getPublishedUrl(),
      editUrl: form.getEditUrl(),
      title: title,
      questionCount: questions.length,
      pageCount: pageCount,
      totalPoints: totalPoints,
      createdAt: new Date().toISOString()
    });
  } catch (error) {
    return jsonResponse({
      ok: false,
      error: "خطأ أثناء إنشاء النموذج: " + String(error && error.message ? error.message : error)
    });
  }
}

function jsonResponse(data) {
  return ContentService
    .createTextOutput(JSON.stringify(data))
    .setMimeType(ContentService.MimeType.JSON);
}
""".trimIndent()
}
