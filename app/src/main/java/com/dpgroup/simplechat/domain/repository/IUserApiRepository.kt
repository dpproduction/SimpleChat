package com.dpgroup.simplechat.domain.repository

import com.dpgroup.simplechat.domain.api.model.ProfileApiModel
import com.dpgroup.simplechat.domain.model.User

interface IUserApiRepository {

    suspend fun getUser(): ProfileApiModel

    suspend fun updateUser(user: User): ProfileApiModel?
}