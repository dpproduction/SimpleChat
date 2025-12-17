package com.dpgroup.simplechat.data.local

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.data.local.room.dao.ChatDao
import com.dpgroup.simplechat.data.local.room.dao.MessageDao
import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.domain.model.Message
import com.dpgroup.simplechat.domain.repository.IChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val chatDao: ChatDao,
    private val messageDao: MessageDao,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IChatRepository {

    override fun getAllChats(): Flow<List<Chat>> = chatDao.getAllChats().flowOn(coroutineDispatchers.io)

    override fun getMessages(chatId: Long): Flow<List<Message>> = messageDao.getMessagesForChat(chatId)
        .flowOn(coroutineDispatchers.io)

    override suspend fun getMessageById(msgId: Long): Message? = withContext(coroutineDispatchers.io) {
        messageDao.getMessageById(msgId)
    }

    override suspend fun insertChat(chat: Chat) = withContext(coroutineDispatchers.io) {
        chatDao.insertChat(chat)
    }

    override suspend fun insertMessage(message: Message) = withContext(coroutineDispatchers.io) {
        messageDao.insertMessage(message)
    }

    override suspend fun updateChatLastMessageId(chatId: Long, msgId: Long?) =
        withContext(coroutineDispatchers.io) {
            chatDao.updateLastMessageId(chatId, msgId)
        }
}
