package com.dpgroup.simplechat.data.local

import android.content.SharedPreferences
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit
import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

@Singleton
class TokenRepository @Inject constructor(
    private val sharedPreferences: SharedPreferences,
    private val coroutineDispatchers: CoroutineDispatchers,
) : ITokenRepository {
    private val mutex = Mutex()

    private var accessToken: String? = null
    private var refreshToken: String? = null

    override suspend fun putTokens(
        accessToken: String,
        refreshToken: String,
    ) = withContext(coroutineDispatchers.io) {
        mutex.withLock {
            this@TokenRepository.accessToken = accessToken
            this@TokenRepository.refreshToken = refreshToken
            sharedPreferences.edit(commit = true) {
                putString(KEY_ACCESS_TOKEN, accessToken)
                putString(KEY_REFRESH_TOKEN, refreshToken)
            }
        }
    }

    override suspend fun getAccessToken(): String? {
        mutex.withLock {
            if (accessToken == null) {
                accessToken = sharedPreferences.getString(KEY_ACCESS_TOKEN, null)
            }
            return accessToken
        }
    }

    override suspend fun getRefreshToken(): String? {
        mutex.withLock {
            if (refreshToken == null) {
                refreshToken = sharedPreferences.getString(KEY_REFRESH_TOKEN, null)
            }
            return refreshToken
        }
    }

    override suspend fun clear() {
        mutex.withLock {
            accessToken = null
            refreshToken = null
            sharedPreferences.edit(commit = true) {
                putString(KEY_ACCESS_TOKEN, null)
                putString(KEY_REFRESH_TOKEN, null)
            }
        }
    }

    private companion object {
        const val KEY_ACCESS_TOKEN = "key_access_token"
        const val KEY_REFRESH_TOKEN = "key_refresh_token"
    }
}