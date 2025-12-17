package com.dpgroup.simplechat.presentation.main

import androidx.lifecycle.ViewModel
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val userRepository: IUserLocalRepository,
) : ViewModel() {

    val logoutEventFlow = userRepository.onUnauthorizedFlow

    fun checkIsLoggedIn(): Boolean = runBlocking { userRepository.getUserId() != null }
}