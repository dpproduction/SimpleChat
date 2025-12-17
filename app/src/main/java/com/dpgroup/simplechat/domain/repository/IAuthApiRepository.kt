package com.dpgroup.simplechat.domain.repository

import com.dpgroup.simplechat.domain.api.model.CheckAuthCodeResponse
import com.dpgroup.simplechat.domain.api.model.RegisterResponse
import com.dpgroup.simplechat.domain.api.model.SendAuthCodeResponse

interface IAuthApiRepository {

    suspend fun register(
        phone: String,
        name: String,
        username: String,
    ): RegisterResponse

    suspend fun sendAuthCode(phone: String): SendAuthCodeResponse

    suspend fun checkAuthCode(
        phone: String,
        code: String,
    ): CheckAuthCodeResponse
}