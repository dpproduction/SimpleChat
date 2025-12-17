package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.domain.repository.ITokenRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.ILogoutUseCase
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val tokenRepository: ITokenRepository,
    private val userRepository: IUserLocalRepository,
) : ILogoutUseCase {

    override suspend fun invoke() {
        tokenRepository.clear()
        userRepository.clearUser()
        userRepository.onUnauthorized()
    }
}