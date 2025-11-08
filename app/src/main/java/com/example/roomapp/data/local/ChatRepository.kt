package com.example.roomapp.data.local

import android.util.Log
import com.example.roomapp.data.local.db.dao.ChatMessageDao
import com.example.roomapp.data.remote.api.GeminiApiService
import com.example.roomapp.data.remote.model.ChatModel
import com.example.roomapp.data.remote.model.ContentModel
import com.example.roomapp.data.remote.model.GeminiRequestModel
import com.example.roomapp.data.remote.model.PartModel
import com.example.roomapp.data.remote.remoteUtils.toEntity
import com.example.roomapp.data.remote.remoteUtils.toUiModel
import javax.inject.Inject

class ChatRepository @Inject constructor(
    private val dao: ChatMessageDao,
    private val apiService: GeminiApiService
) {

    private val apiKey = "AIzaSyDnOMVAKl2sn9KFaPtgkwW3Br59CEzTrFk"

    suspend fun addMessage(message: ChatModel) {
        dao.addMessage(message.toEntity())
    }

    suspend fun getAllMessages(): List<ChatModel> = dao.getAllMessages().map {
        it.toUiModel()
    }

    suspend fun getGeminiChat(): String {
        val previousMessages = dao.getAllMessages().map {
            it.toUiModel()
        }.takeLast(100)
        val contents = previousMessages.map {
            ContentModel(
                role = if (it.isUserMessage) "user" else "model",
                parts = listOf(PartModel(it.message))
            )
        }
        val request = GeminiRequestModel(contents)
        try {
            val response = apiService.generateContent(request, apiKey)
            return response.body()?.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: "پاسخی دریافت نشد..."
        } catch (e: Exception) {
            Log.e("CONNECTION_GEMINI", e.message.toString())
            return "خطا در ارتباط : ${e.message}"
        }
    }
}