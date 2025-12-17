package com.dpgroup.simplechat.domain.usecase

interface IPostMessageUseCase {
    suspend fun invoke(chatId: Long, text: String)
}