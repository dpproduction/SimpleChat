package com.dpgroup.simplechat.domain.usecase

import com.dpgroup.simplechat.domain.model.ChatMessageUi
import kotlinx.coroutines.flow.Flow

interface IGetMessagesUseCase {
    fun invoke(chatId: Long): Flow<List<ChatMessageUi>>
}