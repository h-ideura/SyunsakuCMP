package jp.mattya.app.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import jp.mattya.app.data.ChatMessage
import jp.mattya.app.data.ChatSession
import jp.mattya.app.data.FakeAIService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class ChatViewModel : ViewModel() {
    
    private val aiService = FakeAIService()
    
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                id = Uuid.random().toString(),
                content = "こんにちは！どのようなお手伝いができますか？",
                isFromUser = false,
                timestamp = 0L
            )
        )
    )
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    fun sendMessage(message: String) {
        if (message.isBlank()) return
        
        val userMessage = ChatMessage(
            id = Uuid.random().toString(),
            content = message,
            isFromUser = true,
            timestamp = 0L
        )
        
        _messages.value = _messages.value + userMessage
        _uiState.value = _uiState.value.copy(isLoading = true)
        
        viewModelScope.launch {
            try {
                val response = aiService.getResponse(message)
                val aiMessage = ChatMessage(
                    id = Uuid.random().toString(),
                    content = response,
                    isFromUser = false,
                    timestamp = 0L
                )
                _messages.value = _messages.value + aiMessage
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    id = Uuid.random().toString(),
                    content = "申し訳ございません。エラーが発生しました。",
                    isFromUser = false,
                    timestamp = 0L
                )
                _messages.value = _messages.value + errorMessage
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }
    
    fun clearMessages() {
        _messages.value = listOf(
            ChatMessage(
                id = Uuid.random().toString(),
                content = "こんにちは！どのようなお手伝いができますか？",
                isFromUser = false,
                timestamp = 0L
            )
        )
    }
}

data class ChatUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)