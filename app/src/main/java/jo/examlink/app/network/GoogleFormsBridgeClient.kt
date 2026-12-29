package jo.examlink.app.network

import jo.examlink.app.data.CreatedFormResult
import jo.examlink.app.data.GeneratedExam
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException

sealed class BridgeResult<out T> {
    data class Success<T>(val data: T) : BridgeResult<T>()
    data class Failure(val messageAr: String) : BridgeResult<Nothing>()
}

object GoogleFormsBridgeClient {

    fun validateScriptUrl(rawUrl: String): String? {
        val url = rawUrl.trim()
        if (url.isEmpty()) {
            return "رابط Google Apps Script غير مضاف بعد. افتح تبويب «الربط» واتبع الخطوات البسيطة لربطه مرة واحدة."
        }
        if (!url.startsWith("https://script.google.com/")) {
            return "رابط السكربت غير صحيح. يجب أن يبدأ بـ https://script.google.com/"
        }
        if (!url.endsWith("/exec") && !url.contains("/exec?")) {
            return "تأكد من نسخ رابط النشر النهائي (Web app URL) الذي ينتهي بـ /exec وليس رابط صفحة التعديل."
        }
        return null
    }

    fun buildPayloadJson(exam: GeneratedExam): JSONObject = JSONObject().apply {
        put("title", exam.title)
        put("description", exam.description)
        put("subject", exam.subject)
        put("pageCount", exam.pageCount)
        put("includeStudentName", exam.includeStudentName)
        put("isJordanMinisterial", exam.isJordanMinisterial)
        put("session", exam.session.labelAr)
        put("difficulty", exam.difficulty.labelAr)
        put(
            "questions",
            JSONArray().apply {
                exam.questions.forEach { q ->
                    put(
                        JSONObject().apply {
                            put("text", q.text)
                            put("options", JSONArray(q.options))
                            put("correctIndex", q.correctIndex)
                            put("points", q.points)
                            put("explanation", q.explanation)
                            put("topic", q.topic)
                        }
                    )
                }
            }
        )
    }

    fun parseCreateResponse(rawBody: String, exam: GeneratedExam): BridgeResult<CreatedFormResult> {
        val trimmed = rawBody.trim()
        if (trimmed.isEmpty()) {
            return BridgeResult.Failure("أرجع السكربت استجابة فارغة. تأكد من إعادة نشر Web app بعد لصق الكود.")
        }
        if (trimmed.startsWith("<!DOCTYPE", ignoreCase = true) || trimmed.startsWith("<html", ignoreCase = true)) {
            return BridgeResult.Failure(
                "رجعت صفحة ويب بدلاً من بيانات الامتحان. غالباً صلاحية الوصول غير مضبوطة على «أي شخص (Anyone)» في إعدادات النشر."
            )
        }
        return try {
            val json = JSONObject(trimmed)
            if (!json.optBoolean("ok", false)) {
                val err = json.optString("error").ifBlank { "حدث خطأ غير معروف داخل السكربت." }
                return BridgeResult.Failure(err)
            }
            val formUrl = json.optString("formUrl").trim()
            if (!formUrl.startsWith("https://")) {
                return BridgeResult.Failure("لم يُرجِع السكربت رابط Google Form صالحاً. تحقق من كود السكربت وصلاحيات Google Forms.")
            }
            BridgeResult.Success(
                CreatedFormResult(
                    formId = json.optString("formId"),
                    formUrl = formUrl,
                    editUrl = json.optString("editUrl"),
                    title = json.optString("title", exam.title),
                    questionCount = json.optInt("questionCount", exam.questions.size),
                    pageCount = json.optInt("pageCount", exam.pageCount),
                    totalPoints = json.optInt("totalPoints", exam.totalPoints)
                )
            )
        } catch (_: Exception) {
            BridgeResult.Failure("تعذّر قراءة رد السكربت. تأكد أن رابط Web app هو الإصدار الأحدث المنتهي بـ /exec.")
        }
    }

    suspend fun testConnection(rawUrl: String): BridgeResult<String> = withContext(Dispatchers.IO) {
        val validationError = validateScriptUrl(rawUrl)
        if (validationError != null) return@withContext BridgeResult.Failure(validationError)

        try {
            val body = executeWithRedirect(rawUrl.trim(), method = "GET", jsonBody = null)
            val trimmed = body.trim()
            if (trimmed.startsWith("<!DOCTYPE", ignoreCase = true) || trimmed.startsWith("<html", ignoreCase = true)) {
                return@withContext BridgeResult.Failure(
                    "الرابط يطلب تسجيل دخول Google. أعد نشر السكربت واجعل «من لديه حق الوصول» = «أي شخص (Anyone)»."
                )
            }
            val json = JSONObject(trimmed)
            if (json.optBoolean("ok", false)) {
                BridgeResult.Success(json.optString("message", "تم الاتصال بنجاح. الجسر جاهز لإنشاء الامتحانات."))
            } else {
                BridgeResult.Failure(json.optString("error", "رد السكربت غير متوقع."))
            }
        } catch (_: UnknownHostException) {
            BridgeResult.Failure("لا يوجد اتصال بالإنترنت. تحقق من الشبكة ثم حاول مجدداً.")
        } catch (_: SocketTimeoutException) {
            BridgeResult.Failure("انتهت مهلة الاتصال بالسكربت. حاول مرة أخرى بعد لحظات.")
        } catch (e: Exception) {
            BridgeResult.Failure("تعذّر الاتصال بالسكربت: ${e.localizedMessage ?: "خطأ في الشبكة"}")
        }
    }

    suspend fun createGoogleForm(
        rawUrl: String,
        exam: GeneratedExam
    ): BridgeResult<CreatedFormResult> = withContext(Dispatchers.IO) {
        val validationError = validateScriptUrl(rawUrl)
        if (validationError != null) return@withContext BridgeResult.Failure(validationError)

        val payload = buildPayloadJson(exam).toString()
        try {
            val responseBody = executeWithRedirect(rawUrl.trim(), method = "POST", jsonBody = payload)
            parseCreateResponse(responseBody, exam)
        } catch (_: UnknownHostException) {
            BridgeResult.Failure("لا يوجد اتصال بالإنترنت. تحقق من الشبكة وحاول مرة أخرى.")
        } catch (_: SocketTimeoutException) {
            BridgeResult.Failure("استغرق إنشاء النموذج وقتاً أطول من المعتاد. جرب عدداً أقل من الأسئلة أو أعد المحاولة.")
        } catch (e: Exception) {
            BridgeResult.Failure("فشل الاتصال بجسر Google Apps Script: ${e.localizedMessage ?: "خطأ غير معروف"}")
        }
    }

    /**
     * Google Apps Script web apps respond to POST with a 302 redirect to
     * script.googleusercontent.com which must be fetched via GET.
     */
    private fun executeWithRedirect(
        startUrl: String,
        method: String,
        jsonBody: String?
    ): String {
        var currentUrl = startUrl
        var currentMethod = method
        var bodyToSend = jsonBody
        var redirects = 0

        while (redirects < 6) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                instanceFollowRedirects = false
                requestMethod = currentMethod
                connectTimeout = 20_000
                readTimeout = 45_000
                setRequestProperty("Accept", "application/json")
                if (currentMethod == "POST" && bodyToSend != null) {
                    doOutput = true
                    setRequestProperty("Content-Type", "text/plain; charset=UTF-8")
                }
            }

            if (currentMethod == "POST" && bodyToSend != null) {
                OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                    writer.write(bodyToSend)
                    writer.flush()
                }
            }

            val code = conn.responseCode
            if (code in listOf(
                    HttpURLConnection.HTTP_MOVED_TEMP,
                    HttpURLConnection.HTTP_MOVED_PERM,
                    HttpURLConnection.HTTP_SEE_OTHER,
                    307,
                    308
                )
            ) {
                val location = conn.getHeaderField("Location")
                conn.disconnect()
                if (location.isNullOrBlank()) {
                    throw IllegalStateException("إعادة توجيه بدون عنوان من Google Apps Script.")
                }
                currentUrl = URL(URL(currentUrl), location).toString()
                currentMethod = "GET"
                bodyToSend = null
                redirects++
                continue
            }

            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream?.let {
                BufferedReader(InputStreamReader(it, Charsets.UTF_8)).use { r -> r.readText() }
            }.orEmpty()
            conn.disconnect()

            if (code == HttpURLConnection.HTTP_UNAUTHORIZED || code == HttpURLConnection.HTTP_FORBIDDEN) {
                throw IllegalStateException("رفضت Google الوصول (رمز $code). تأكد أن الصلاحية مضبوطة على «أي شخص (Anyone)».")
            }
            if (code !in 200..299 && text.isBlank()) {
                throw IllegalStateException("خطأ من الخادم (رمز $code).")
            }
            return text
        }
        throw IllegalStateException("تجاوز السكربت عدد عمليات إعادة التوجيه المسموح بها.")
    }
}
