package com.dpgroup.simplechat.presentation.chat.model

import com.dpgroup.simplechat.domain.model.ChatMessageUi

data class ChatScreenState(
    val messages: List<ChatMessageUi> = emptyList<ChatMessageUi>(),
    val loading: Boolean = false,
)