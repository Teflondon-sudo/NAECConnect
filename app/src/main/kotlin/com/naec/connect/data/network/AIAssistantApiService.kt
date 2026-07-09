package com.naec.connect.data.network

import retrofit2.http.Body
import retrofit2.http.POST

// ============ AI ASSISTANT API SERVICE ============

interface AIAssistantApiService {
    
    @POST("api/v1/ai/chat")
    suspend fun sendMessage(
        @Body request: AIChatRequest
    ): ApiResponse<AIChatResponse>
    
    @POST("api/v1/ai/generate-response")
    suspend fun generateResponse(
        @Body request: AIGenerateRequest
    ): ApiResponse<AIGenerateResponse>
}

// ============ AI API DTOs ============

@kotlinx.serialization.Serializable
data class AIChatRequest(
    val userId: String,
    val message: String,
    val conversationId: String? = null,
    val context: Map<String, String>? = null
)

@kotlinx.serialization.Serializable
data class AIChatResponse(
    val conversationId: String,
    val response: String,
    val confidence: Float,
    val suggestedFollowUps: List<String>,
    val timestamp: String
)

@kotlinx.serialization.Serializable
data class AIGenerateRequest(
    val userId: String,
    val query: String,
    val type: String,
    val parameters: Map<String, String>? = null
)

@kotlinx.serialization.Serializable
data class AIGenerateResponse(
    val generatedContent: String,
    val contentType: String,
    val metadata: Map<String, String>,
    val timestamp: String
)
