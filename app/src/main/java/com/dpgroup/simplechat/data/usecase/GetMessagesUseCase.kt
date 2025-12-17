package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.domain.model.ChatMessageUi
import com.dpgroup.simplechat.domain.repository.IChatRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IGetMessagesUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetMessagesUseCase @Inject constructor(
    private val chatRepository: IChatRepository,
    private val userRepository: IUserLocalRepository,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IGetMessagesUseCase {

    override fun invoke(chatId: Long): Flow<List<ChatMessageUi>> {
        return chatRepository.getMessages(chatId).map { messages ->
            messages.map { message ->
                ChatMessageUi(
                    id = message.id,
                    text = message.text,
                    isMine = message.senderId == userRepository.getUserId(),
                    chatId = message.chatId,
                    sender = message.senderId?.let { userRepository.getUser(it).firstOrNull() } ,
                    timestamp = message.timestamp,
                )
            }
        }.flowOn(coroutineDispatchers.io)
    }
}