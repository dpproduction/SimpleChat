package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.domain.repository.IChatRepository
import com.dpgroup.simplechat.domain.usecase.IGetChatListUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class GetChatListUseCase @Inject constructor(
    private val chatRepository: IChatRepository,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IGetChatListUseCase {
    override suspend fun invoke(): Flow<List<Chat>> = flow {
        val currentChats = chatRepository.getAllChats().first()
        if (currentChats.isEmpty()) {
            val newChat = Chat(
                id = 1,
                title = "New chat",
                lastMessageId = null,
                avatarUrl = "https://images.pexels.com/photos/674010/pexels-photo-674010.jpeg?auto=compress&cs=tinysrgb&dpr=1&w=500",
            )

            chatRepository.insertChat(newChat)
        }

        chatRepository.getAllChats().onEach { chatList ->
            chatList.map {
                if (it.lastMessageId != null) {
                    val message = chatRepository.getMessageById(it.lastMessageId)
                    it.lastMessage = message
                }
            }
        }.let {
            emitAll(it)
        }
    }.flowOn(coroutineDispatchers.io)
}