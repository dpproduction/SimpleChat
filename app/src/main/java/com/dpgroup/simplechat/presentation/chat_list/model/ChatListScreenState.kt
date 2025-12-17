package com.dpgroup.simplechat.presentation.chat_list.model

import com.dpgroup.simplechat.domain.model.Chat

data class ChatListScreenState(
    val chats: List<Chat> = emptyList(),
    val loading: Boolean = false,
)