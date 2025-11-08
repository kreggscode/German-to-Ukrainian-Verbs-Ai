package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.remote.ChatMessage
import com.kreggscode.german_ukrainianverbs.data.remote.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    fun sendMessage(userMessage: String) {
        // Add user message
        _messages.value = _messages.value + ChatMessage(role = "user", content = userMessage)
        _isLoading.value = true
        
        viewModelScope.launch {
            val result = aiService.chatWithAI(
                userMessage = userMessage,
                conversationHistory = _messages.value,
                language = "both"
            )
            
            result.onSuccess { aiResponse ->
                _messages.value = _messages.value + ChatMessage(role = "assistant", content = aiResponse)
            }.onFailure {
                _messages.value = _messages.value + ChatMessage(
                    role = "assistant",
                    content = "I apologize, but I'm having trouble connecting right now. Please check your internet connection and try again."
                )
            }
            
            _isLoading.value = false
        }
    }
}
