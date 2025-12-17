package com.dpgroup.simplechat.data.remote

import android.net.Uri
import android.util.Base64
import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.domain.IResourceProvider
import com.dpgroup.simplechat.domain.api.model.AvatarUploadApiModel
import com.dpgroup.simplechat.domain.api.model.ProfileApiModel
import com.dpgroup.simplechat.domain.api.model.ProfileUpdateRequest
import com.dpgroup.simplechat.domain.model.User
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.net.toUri

@Singleton
class UserApiRepository @Inject constructor(
    private val userApiService: UserApiService,
    private val coroutineDispatchers: CoroutineDispatchers,
    private val resourceProvider: IResourceProvider,
) : IUserApiRepository {

    override suspend fun getUser(): ProfileApiModel = withContext(coroutineDispatchers.io) {
        userApiService.getUserProfile().profileData
    }

    override suspend fun updateUser(user: User): ProfileApiModel? = withContext(coroutineDispatchers.io) {
        val avatarUploadApiModel = user.avatar?.let {
            try {
                uriToBase64(it.toUri())
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }?.let { avatarBase64 ->
                AvatarUploadApiModel(
                    filename = it,
                    base64 = avatarBase64
                )
            }
        }

        val profileUpdateRequest = ProfileUpdateRequest(
            name = user.name,
            username = user.username,
            birthday = user.birthday ?: "2025-12-17",
            city = user.city,
            vk = user.vk,
            instagram = user.instagram,
            status = user.status,
            avatar = avatarUploadApiModel
        )
        userApiService.updateUser(profileUpdateRequest).profileData
    }

    private fun uriToBase64(uri: Uri): String {
        val inputStream = resourceProvider.getContentResolver().openInputStream(uri)
            ?: throw IllegalStateException("Cannot open input stream")
        val bytes = inputStream.use { it.readBytes() }
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }
}