package com.dpgroup.simplechat.data.remote.interceptor

import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.data.usecase.RefreshTokenUseCase
import com.dpgroup.simplechat.domain.IResourceProvider
import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.api.model.RefreshTokenRequest
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.net.HttpURLConnection
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccessTokenInterceptor @Inject constructor(
    private val tokenRepository: ITokenRepository,
    private val refreshTokenUseCase: RefreshTokenUseCase,
    private val resourceProvider: IResourceProvider,
) : Interceptor {
    private val mutex = Mutex()

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val accessToken = runBlocking { tokenRepository.getAccessToken() }
        val requestWithToken = addTokenHeader(request, accessToken)
        val response = chain.proceed(requestWithToken)
        if (!response.isSuccessful && response.code == HttpURLConnection.HTTP_UNAUTHORIZED) {
            response.close()
            return proceedWithRefreshToken(chain, request, accessToken ?: "")
        }
        return response
    }

    private fun proceedWithRefreshToken(
        chain: Interceptor.Chain,
        originalRequest: Request,
        expiredToken: String = "",
    ): Response {
        val refreshedToken = refreshTokenInternal(expiredToken)
        val requestWithFreshToken = addTokenHeader(originalRequest, refreshedToken)
        return chain.proceed(requestWithFreshToken)
    }

    private fun addTokenHeader(request: Request, token: String?): Request {
        val builder = request.newBuilder()
            .addHeader("Accept", "application/json")
            .addHeader("Content-Type", "application/json")
        if (!token.isNullOrBlank()) {
            builder.addHeader("Authorization", "Bearer $token")
        }
        return builder.build()
    }

    /**
     * In case refresh token has been requested during several requests simultaneously -
     * this method will perform the only one token refresh on server and will return it to all other callers once it is ready
     */
    private fun refreshTokenInternal(expiredToken: String): String = runBlocking {
        mutex.withLock {
            val currentAccessToken = tokenRepository.getAccessToken()
            if (currentAccessToken != null && currentAccessToken != expiredToken) {
                // Already refreshed token
                currentAccessToken
            } else {
                tokenRepository.getRefreshToken()?.let {
                    refreshTokenUseCase.invoke(RefreshTokenRequest(it)).accessToken
                } ?: throw ApiException(
                    resourceProvider.getString(R.string.error_auth_required),
                    HttpURLConnection.HTTP_UNAUTHORIZED
                )
            }
        }
    }
}