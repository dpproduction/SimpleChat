package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.data.mapper.toLocalUser
import com.dpgroup.simplechat.data.remote.IBaseUrlProvider
import com.dpgroup.simplechat.domain.model.User
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IGetUserProfileUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class GetUserProfileUseCase @Inject constructor(
    private val userRepository: IUserLocalRepository,
    private val userApiRepository: IUserApiRepository,
    private val baseUrlProvider: IBaseUrlProvider,
) : IGetUserProfileUseCase {

    override suspend fun invoke(): Flow<User?> = channelFlow {
        val userId = userRepository.getUserId() ?: return@channelFlow

        launch {
            userRepository.getUser(userId).collect { send(it) }
        }

        launch {
            refreshUser()
        }
    }

    private suspend fun refreshUser() {
        try {
            val profileApiModel = userApiRepository.getUser()
            userRepository.updateUser(profileApiModel.toLocalUser(baseUrlProvider.getBaseUrl()))
        } catch (_: Exception) { }
    }
}