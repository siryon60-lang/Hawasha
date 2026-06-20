package com.example.data

import com.example.BuildConfig
import com.squareup.moshi.JsonClass
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class Part(
    val text: String? = null
)

@JsonClass(generateAdapter = true)
data class Content(
    val parts: List<Part>
)

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Candidate(
    val content: Content? = null
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    val candidates: List<Candidate>? = null
)

interface GeminiApi {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiService {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    val api: GeminiApi = retrofit.create(GeminiApi::class.java)

    fun getApiKey(): String {
        return BuildConfig.GEMINI_API_KEY
    }

    fun optimizePromptForSudaneseAgri(query: String, expertName: String, specialty: String): String {
        return """
            The user is consulting you via 'Hawasha' (the Sudanese Agricultural Digital Hub).
            You are playing the role of '$expertName', a certified '$specialty' in Sudan.
            
            USER QUESTION: "$query"
            
            INSTRUCTIONS:
            - Provide a highly professional, compassionate, and practical answer in a bilingual format or matching the user's language (mostly Sudanese Arabic and English agricultural terms, like 'حواشة', 'سراب', 'سماد', 'جوال').
            - Ground your geographic reference utilizing googleMaps. Refer specifically to locations in Sudan such as Al Jazirah (مدني), Al Qadarif (القضارف), River Nile (شندي / الدامر), Sennar, or Khartoum markets, mentioning where crop collection schemes or veterinary research laboratories are located.
            - Focus on local solutions, water-saving techniques, and realistic prices (valued in Sudanese Pounds - SDG).
        """.trimIndent()
    }

    suspend fun getAdvisoryResponse(query: String, expertName: String, specialty: String): String {
        val apiKey = getApiKey()
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return "Advisory Service Note: Gemini API key is missing. For complete AI responses, please configure your key in AI Studio. However, as your agricultural consultant, I recommend monitoring water levels and consulting local Al Jazirah supervisors immediately."
        }

        val prompt = optimizePromptForSudaneseAgri(query, expertName, specialty)
        val requestBody = GeminiRequest(
            contents = listOf(Content(parts = listOf(Part(text = prompt)))),
            systemInstruction = Content(parts = listOf(Part(text = "You are a friendly and expert Sudanese agricultural advisor grounded in Google Maps geography.")))
        )

        return try {
            val response = api.generateContent(apiKey, requestBody)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text 
                ?: "No response could be generated. Please try again."
        } catch (e: Exception) {
            "Consultation Error: ${e.message ?: "Network timeout connecting to the AI services."} Offline recommendation: Check soil humidity manually."
        }
    }
}
