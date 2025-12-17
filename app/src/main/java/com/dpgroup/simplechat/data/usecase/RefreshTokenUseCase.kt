package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.data.remote.AuthApiService
import com.dpgroup.simplechat.domain.api.model.RefreshTokenRequest
import com.dpgroup.simplechat.domain.api.model.RefreshTokenResponse
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import com.dpgroup.simplechat.domain.usecase.IRefreshTokenUseCase
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RefreshTokenUseCase @Inject constructor(
    private val authApiService: AuthApiService,
    private val coroutineDispatchers: CoroutineDispatchers,
    private val tokenRepository: ITokenRepository,
) : IRefreshTokenUseCase {

    override suspend fun invoke(refreshTokenRequest: RefreshTokenRequest): RefreshTokenResponse =
        withContext(coroutineDispatchers.io) {
            val response = authApiService.refreshToken(refreshTokenRequest)
            tokenRepository.putTokens(response.accessToken, response.refreshToken)
            return@withContext response
        }
}