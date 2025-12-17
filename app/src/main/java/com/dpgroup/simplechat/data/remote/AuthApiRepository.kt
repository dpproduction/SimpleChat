package com.dpgroup.simplechat.data.remote

import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.domain.api.model.CheckAuthCodeRequest
import com.dpgroup.simplechat.domain.api.model.CheckAuthCodeResponse
import com.dpgroup.simplechat.domain.api.model.RegisterRequest
import com.dpgroup.simplechat.domain.api.model.RegisterResponse
import com.dpgroup.simplechat.domain.api.model.SendAuthCodeRequest
import com.dpgroup.simplechat.domain.api.model.SendAuthCodeResponse
import com.dpgroup.simplechat.domain.repository.IAuthApiRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthApiRepository @Inject constructor(
    private val authApiService: AuthApiService,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IAuthApiRepository {

    override suspend fun register(
        phone: String,
        name: String,
        username: String,
    ): RegisterResponse = withContext(coroutineDispatchers.io) {
        authApiService.register(RegisterRequest(phone, name, username))
    }

    override suspend fun sendAuthCode(phone: String): SendAuthCodeResponse =
        withContext(coroutineDispatchers.io) {
            authApiService.sendAuthCode(SendAuthCodeRequest(phone))
        }

    override suspend fun checkAuthCode(
        phone: String,
        code: String,
    ): CheckAuthCodeResponse = withContext(coroutineDispatchers.io) {
        authApiService.checkAuthCode(CheckAuthCodeRequest(phone, code))
    }
}