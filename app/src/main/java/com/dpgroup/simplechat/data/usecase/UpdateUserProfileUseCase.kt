package com.dpgroup.simplechat.data.usecase

import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.model.User
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import com.dpgroup.simplechat.domain.usecase.IUpdateUserProfileUseCase
import javax.inject.Inject

class UpdateUserProfileUseCase @Inject constructor(
    private val userLocalRepository: IUserLocalRepository,
    private val userApiRepository: IUserApiRepository,
) : IUpdateUserProfileUseCase {
    override suspend fun invoke(user: User) {
        userLocalRepository.updateUser(user)
        try {
            userApiRepository.updateUser(user)
        } catch (e: ApiException) {
            e.printStackTrace()
        }
    }
}