package com.dpgroup.simplechat.domain.model

data class ChatMessageUi(
    val id: Long,
    val chatId: Long,
    var sender: User?,
    val text: String,
    val timestamp: Long,
    val isMine: Boolean,
)