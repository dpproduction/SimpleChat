package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.mapper.toLocalUser
import com.dpgroup.simplechat.data.remote.IBaseUrlProvider
import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.repository.IAuthApiRepository
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IVerificationUseCase
import com.dpgroup.simplechat.domain.usecase.VerificationResult
import javax.inject.Inject

class VerificationUseCase @Inject constructor(
    private val authRepository: IAuthApiRepository,
    private val tokenRepository: ITokenRepository,
    private val userRepository: IUserLocalRepository,
    private val userApiRepository: IUserApiRepository,
    private val baseUrlProvider: IBaseUrlProvider,
) : IVerificationUseCase {

    override suspend fun invoke(
        phone: String,
        code: String,
    ): VerificationResult {
        try {
            val result = authRepository.checkAuthCode(phone, code)
            if (result.accessToken != null && result.refreshToken != null) {
                tokenRepository.putTokens(result.accessToken, result.refreshToken)
            }
            result.userId?.let {
                userRepository.saveUserId(it)
                refreshUser()
            }
            return VerificationResult(isUserExists = result.isUserExists)
        } catch (e: ApiException) {
            return VerificationResult(error = e.error)
        }
    }

    private suspend fun refreshUser() {
        val profileApiModel = userApiRepository.getUser()
        userRepository.insertUser(profileApiModel.toLocalUser(baseUrlProvider.getBaseUrl()))
    }
}