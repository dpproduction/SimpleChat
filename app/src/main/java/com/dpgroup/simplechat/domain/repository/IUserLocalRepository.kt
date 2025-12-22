package com.dpgroup.simplechat.domain.repository

import com.dpgroup.simplechat.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow

interface IUserLocalRepository {

    val onUnauthorizedFlow: SharedFlow<Unit>

    suspend fun saveUserId(userId: Long)

    suspend fun getUserId(): Long?

    fun getUser(userId: Long): Flow<User?>

    fun getAllUsers(): Flow<List<User>>

    suspend fun insertUser(user: User)

    suspend fun updateUser(user: User)

    suspend fun clearUser()

    suspend fun onUnauthorized()
}