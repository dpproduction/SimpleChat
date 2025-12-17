package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.mapper.toLocalUser
import com.dpgroup.simplechat.data.remote.IBaseUrlProvider
import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.repository.IAuthApiRepository
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IRegistrationUseCase
import com.dpgroup.simplechat.domain.usecase.RegistrationResult
import javax.inject.Inject

class RegistrationUseCase @Inject constructor(
    private val authRepository: IAuthApiRepository,
    private val tokenRepository: ITokenRepository,
    private val userRepository: IUserLocalRepository,
    private val userApiRepository: IUserApiRepository,
    private val baseUrlProvider: IBaseUrlProvider,
) : IRegistrationUseCase {

    override suspend fun invoke(
        phone: String,
        name: String,
        username: String,
    ): RegistrationResult {
        try {
            val result = authRepository.register(phone, name, username)
            tokenRepository.putTokens(result.accessToken, result.refreshToken)
            userRepository.saveUserId(result.userId)
            refreshUser()
            return RegistrationResult()
        } catch (e: ApiException) {
            return RegistrationResult(error = e.error)
        }
    }

    private suspend fun refreshUser() {
        val profileApiModel = userApiRepository.getUser()
        userRepository.insertUser(profileApiModel.toLocalUser(baseUrlProvider.getBaseUrl()))
    }
}