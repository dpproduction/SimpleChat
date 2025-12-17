package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.domain.model.Message
import com.dpgroup.simplechat.domain.repository.IChatRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IPostMessageUseCase
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PostMessageUseCase @Inject constructor(
    private val chatRepository: IChatRepository,
    private val userRepository: IUserLocalRepository,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IPostMessageUseCase {

    override suspend fun invoke(chatId: Long, text: String) = withContext(coroutineDispatchers.io) {
        val message = Message(
            chatId = chatId,
            senderId = userRepository.getUserId(),
            text = text,
            timestamp = System.currentTimeMillis(),
        )

        chatRepository.insertMessage(message)
    }
}