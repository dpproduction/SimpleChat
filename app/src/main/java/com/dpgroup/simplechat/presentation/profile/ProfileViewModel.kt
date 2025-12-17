package com.dpgroup.simplechat.presentation.profile

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.domain.usecase.IGetUserProfileUseCase
import com.dpgroup.simplechat.domain.usecase.ILogoutUseCase
import com.dpgroup.simplechat.domain.usecase.IUpdateUserProfileUseCase
import com.dpgroup.simplechat.presentation.profile.model.ProfileScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUserProfileUseCase: IGetUserProfileUseCase,
    private val updateUserProfileUseCase: IUpdateUserProfileUseCase,
    private val logoutUseCase: ILogoutUseCase,
) : ViewModel() {

    val profileScreenStateFlow = MutableStateFlow(ProfileScreenState())

    init {
        viewModelScope.launch {
            profileScreenStateFlow.value = ProfileScreenState(loading = true)
            getUserProfileUseCase.invoke().collect {
                profileScreenStateFlow.value = ProfileScreenState(user = it)
            }
        }
    }

    fun updateName(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(name = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun updateBirthday(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(birthday = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun updateCity(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(city = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun updateVk(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(vk = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun updateInstagram(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(instagram = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun updateStatus(value: String) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(status = value)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun uploadAvatar(avatar: Uri) = viewModelScope.launch {
        profileScreenStateFlow.value.user?.copy(avatar = avatar.toString(), avatars = null)?.let {
            updateUserProfileUseCase.invoke(it)
        }
    }

    fun logout() = viewModelScope.launch {
        logoutUseCase.invoke()
    }
}
