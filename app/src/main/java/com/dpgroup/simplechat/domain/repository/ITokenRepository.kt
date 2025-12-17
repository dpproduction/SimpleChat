package com.dpgroup.simplechat.domain.repository

interface ITokenRepository {

    suspend fun putTokens(accessToken: String, refreshToken: String)

    suspend fun getAccessToken(): String?

    suspend fun getRefreshToken(): String?

    suspend fun clear()
}