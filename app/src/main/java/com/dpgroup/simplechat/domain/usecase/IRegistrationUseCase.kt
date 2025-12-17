package com.dpgroup.simplechat.domain.usecase

interface IRegistrationUseCase {
    suspend fun invoke(phone: String, name: String, username: String): RegistrationResult
}

data class RegistrationResult(
    val error: String? = null,
)