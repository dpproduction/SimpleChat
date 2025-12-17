package com.dpgroup.simplechat.presentation.chat

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.domain.model.ChatMessageUi
import com.dpgroup.simplechat.domain.repository.IChatRepository
import com.dpgroup.simplechat.domain.usecase.IGetMessagesUseCase
import com.dpgroup.simplechat.domain.usecase.IPostMessageUseCase
import com.dpgroup.simplechat.presentation.chat.model.ChatScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.lang.RuntimeException
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMessagesUseCase: IGetMessagesUseCase,
    private val postMessageUseCase: IPostMessageUseCase,
    private val chatRepository: IChatRepository,
) : ViewModel() {

    val chat: Chat = savedStateHandle["chat"] ?: throw RuntimeException("Empty argument")

    val chatScreenStateFlow = MutableStateFlow(ChatScreenState())

    init {
        viewModelScope.launch {
            chatScreenStateFlow.value = ChatScreenState(loading = true)
            getMessagesUseCase.invoke(chat.id).collect {
                chatScreenStateFlow.value = ChatScreenState(it)
                it.firstOrNull()?.let { lastMessage ->
                    updateChatLastMessage(lastMessage)
                }
            }
        }
    }

    fun postMessage(text: String) = viewModelScope.launch {
        postMessageUseCase.invoke(chat.id, text)
    }

    private fun updateChatLastMessage(last: ChatMessageUi) = viewModelScope.launch {
        chatRepository.updateChatLastMessageId(chat.id, last.id)
    }
}