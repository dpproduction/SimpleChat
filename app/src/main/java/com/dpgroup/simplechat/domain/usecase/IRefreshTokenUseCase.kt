package com.dpgroup.simplechat.domain.usecase

import com.dpgroup.simplechat.domain.api.model.RefreshTokenRequest
import com.dpgroup.simplechat.domain.api.model.RefreshTokenResponse

interface IRefreshTokenUseCase {
    suspend fun invoke(refreshTokenRequest: RefreshTokenRequest): RefreshTokenResponse
}