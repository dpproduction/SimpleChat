package com.dpgroup.simplechat.domain.usecase

interface IVerificationUseCase {
    suspend fun invoke(phone: String, code: String): VerificationResult
}

data class VerificationResult(
    val isUserExists: Boolean = false,
    val error: String? = null,
)