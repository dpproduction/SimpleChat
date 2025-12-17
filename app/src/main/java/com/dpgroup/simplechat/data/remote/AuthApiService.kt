package com.dpgroup.simplechat.data.remote

import com.dpgroup.simplechat.domain.api.model.CheckAuthCodeRequest
import com.dpgroup.simplechat.domain.api.model.CheckAuthCodeResponse
import com.dpgroup.simplechat.domain.api.model.RefreshTokenRequest
import com.dpgroup.simplechat.domain.api.model.RefreshTokenResponse
import com.dpgroup.simplechat.domain.api.model.RegisterRequest
import com.dpgroup.simplechat.domain.api.model.RegisterResponse
import com.dpgroup.simplechat.domain.api.model.SendAuthCodeRequest
import com.dpgroup.simplechat.domain.api.model.SendAuthCodeResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("/api/v1/users/register/")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse

    @POST("/api/v1/users/send-auth-code/")
    suspend fun sendAuthCode(@Body request: SendAuthCodeRequest): SendAuthCodeResponse

    @POST("/api/v1/users/check-auth-code/")
    suspend fun checkAuthCode(@Body request: CheckAuthCodeRequest): CheckAuthCodeResponse

    @POST("/api/v1/users/refresh-token/")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): RefreshTokenResponse
}
