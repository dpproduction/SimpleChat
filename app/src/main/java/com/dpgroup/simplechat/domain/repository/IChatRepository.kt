package com.dpgroup.simplechat.domain.repository

import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface IChatRepository {
    fun getAllChats(): Flow<List<Chat>>

    fun getMessages(chatId: Long): Flow<List<Message>>

    suspend fun getMessageById(msgId: Long): Message?

    suspend fun insertChat(chat: Chat)

    suspend fun insertMessage(message: Message)

    suspend fun updateChatLastMessageId(chatId: Long, msgId: Long?)
}