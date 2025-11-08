package com.example.roomapp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomapp.data.local.ChatRepository
import com.example.roomapp.data.remote.model.ChatModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository,
) : ViewModel() {
    private val _messages = mutableStateListOf<ChatModel>()
    val message: List<ChatModel> get() = _messages
    var isTyping by mutableStateOf(false)
        private set

    var isLoaded = mutableStateOf(false)
        private set


    init {
        loadPastMessages()
    }

    private fun loadPastMessages() {
        viewModelScope.launch {
            _messages.addAll(repository.getAllMessages())
            delay(2000)
            isLoaded.value = true
        }
    }


    fun sendMessage(message: String) {
        if (message.isBlank()) return
        val userMessage = ChatModel(message, true)
        _messages.add(userMessage)
        viewModelScope.launch {
            repository.addMessage(userMessage)
            isTyping = true
            val responseText = repository.getGeminiChat()
            val response = ChatModel(responseText, false)
            _messages.add(response)
            repository.addMessage(response)
            isTyping = false
        }
    }

}