package com.kreggscode.german_ukrainianverbs.data.remote

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PollinationsAIService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val baseUrl = "https://text.pollinations.ai"
    private val json = Json { ignoreUnknownKeys = true }
    
    /**
     * CRITICAL: Temperature is ALWAYS 1.0 for balanced creativity
     */
    suspend fun generateText(
        prompt: String,
        model: String = "openai",
        systemPrompt: String? = null
    ): Result<String> {
        return try {
            val messages = buildList {
                systemPrompt?.let { 
                    add(ChatMessage(role = "system", content = it))
                }
                add(ChatMessage(role = "user", content = prompt))
            }
            
            val response: HttpResponse = httpClient.post("$baseUrl/openai") {
                contentType(ContentType.Application.Json)
                setBody(ChatRequest(
                    model = model,
                    messages = messages,
                    temperature = 1.0, // ALWAYS 1.0!
                    maxTokens = 1000
                ))
            }
            
            val chatResponse: ChatResponse = response.body()
            Result.success(chatResponse.choices.firstOrNull()?.message?.content ?: "No response")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun explainGermanVerb(
        infinitive: String,
        type: String,
        prefix: String?
    ): Result<String> {
        val systemPrompt = """
            You are an expert German language teacher specializing in verb conjugation and grammar.
            Explain concepts clearly with examples. Focus on separable/inseparable verb mechanics.
        """.trimIndent()
        
        val prompt = buildString {
            append("Explain the German verb '$infinitive' in detail:\n")
            append("- Type: $type\n")
            if (prefix != null) {
                append("- Prefix: $prefix\n")
                if (type == "SEPARABLE") {
                    append("- How the prefix separates in different tenses\n")
                    append("- Where the prefix goes in sentences\n")
                    append("- Perfect tense formation (ge- placement)\n")
                }
            }
            append("- Complete conjugation in all 6 tenses\n")
            append("- Common usage examples\n")
            append("- Tips for learners\n")
        }
        
        return generateText(prompt, systemPrompt = systemPrompt)
    }
    
    suspend fun explainUkrainianVerbPair(
        imperfective: String,
        perfective: String,
        prefix: String?
    ): Result<String> {
        val systemPrompt = """
            You are an expert Ukrainian language teacher specializing in verb aspects.
            Explain the perfective/imperfective system clearly, similar to Polish.
            Emphasize that perfective verbs have NO present tense.
        """.trimIndent()
        
        val prompt = buildString {
            append("Explain the Ukrainian verb pair:\n")
            append("- Imperfective: $imperfective (ongoing/habitual)\n")
            append("- Perfective: $perfective (completed action)\n")
            if (prefix != null) {
                append("- Prefix pattern: $prefix\n")
            }
            append("\nCRITICAL POINTS:\n")
            append("- Why imperfective has ALL 3 tenses (past, present, future)\n")
            append("- Why perfective has NO present tense (only past and future)\n")
            append("- How to choose which aspect to use\n")
            append("- Gender agreement in past tense\n")
            append("- Future tense differences (simple vs compound)\n")
            append("- Complete conjugation for both aspects\n")
            append("- Usage examples showing when to use each\n")
        }
        
        return generateText(prompt, systemPrompt = systemPrompt)
    }
    
    suspend fun chatWithAI(
        userMessage: String,
        conversationHistory: List<ChatMessage>,
        language: String = "both"
    ): Result<String> {
        val systemPrompt = """
            You are a friendly AI assistant specialized in German and Ukrainian languages.
            You help learners understand verb conjugation, grammar, and usage.
            
            For German: Focus on separable/inseparable verbs, 6 tenses, modal verbs.
            For Ukrainian: Focus on perfective/imperfective aspects, 3 tenses, gender agreement.
            
            Be encouraging, clear, and provide examples in both languages when relevant.
        """.trimIndent()
        
        return try {
            val messages = buildList {
                add(ChatMessage(role = "system", content = systemPrompt))
                addAll(conversationHistory.takeLast(5)) // Last 5 messages for context
                add(ChatMessage(role = "user", content = userMessage))
            }
            
            val response: HttpResponse = httpClient.post("$baseUrl/openai") {
                contentType(ContentType.Application.Json)
                setBody(ChatRequest(
                    model = "openai",
                    messages = messages,
                    temperature = 1.0, // ALWAYS 1.0!
                    maxTokens = 800
                ))
            }
            
            val chatResponse: ChatResponse = response.body()
            Result.success(chatResponse.choices.firstOrNull()?.message?.content ?: "No response")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun analyzeScannedObject(
        objectName: String
    ): Result<String> {
        val systemPrompt = """
            You are a language assistant. When given an object name, provide:
            1. German translation with article (der/die/das)
            2. Related German verbs (separable and inseparable)
            3. Ukrainian translation
            4. Related Ukrainian verb pairs (imperfective/perfective)
            5. Brief conjugation examples
        """.trimIndent()
        
        val prompt = """
            Object detected: $objectName
            
            Provide:
            🇩🇪 GERMAN:
            - Noun with article
            - 3 related verbs (mark if separable/inseparable)
            - Brief conjugation examples
            
            🇺🇦 UKRAINIAN:
            - Noun in Cyrillic
            - 3 related verb pairs (imperfective/perfective)
            - Brief conjugation examples
        """.trimIndent()
        
        return generateText(prompt, systemPrompt = systemPrompt)
    }
}

@Serializable
data class ChatRequest(
    val model: String,
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0, // ALWAYS 1.0!
    val maxTokens: Int? = null,
    val stream: Boolean = false
)

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatResponse(
    val choices: List<Choice>
)

@Serializable
data class Choice(
    val message: ChatMessage,
    val finishReason: String? = null
)
