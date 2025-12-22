package com.dpgroup.simplechat.data.local

import android.content.SharedPreferences
import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.data.local.room.dao.UserDao
import com.dpgroup.simplechat.domain.model.User
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

@Singleton
class UserLocalRepository @Inject constructor(
    private val userDao: UserDao,
    private val sharedPreferences: SharedPreferences,
    private val coroutineDispatchers: CoroutineDispatchers,
) : IUserLocalRepository {
    private val logoutEventFlow = MutableSharedFlow<Unit>()

    override val onUnauthorizedFlow: MutableSharedFlow<Unit>
        get() = logoutEventFlow

    private var userId: Long? = null

    override suspend fun saveUserId(userId: Long) {
        this.userId = userId
        sharedPreferences.edit(commit = true) { putLong(USER_ID, userId) }
    }

    override suspend fun getUserId(): Long? {
        if (userId == null) {
            sharedPreferences.getLong(USER_ID, -1L).takeIf { it != -1L }.let {
                userId = it
            }
        }
        return userId
    }

    override fun getUser(userId: Long): Flow<User?> = userDao.getUserById(userId)
        .flowOn(coroutineDispatchers.io)

    override fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers().flowOn(coroutineDispatchers.io)

    override suspend fun insertUser(user: User) = withContext(coroutineDispatchers.io) {
        userDao.insertUser(user)
    }

    override suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    override suspend fun clearUser() {
        this.userId = null
        sharedPreferences.edit(commit = true) { putLong(USER_ID, -1L) }
    }

    override suspend fun onUnauthorized() {
        logoutEventFlow.emit(Unit)
    }

    private companion object {
        const val USER_ID = "user_id"
    }
}