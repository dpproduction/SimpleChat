package com.dpgroup.simplechat.presentation.chat_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.domain.usecase.IGetChatListUseCase
import com.dpgroup.simplechat.presentation.chat_list.model.ChatListScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatListViewModel @Inject constructor(
    private val getChatListUseCase: IGetChatListUseCase
) : ViewModel() {

    val chatListScreenStateFlow = MutableStateFlow(ChatListScreenState())

    init {
        viewModelScope.launch {
            chatListScreenStateFlow.value = ChatListScreenState(loading = true)
            getChatListUseCase.invoke().collect {
                chatListScreenStateFlow.value = ChatListScreenState(chats = it)
            }
        }
    }
}