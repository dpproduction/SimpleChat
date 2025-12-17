package com.dpgroup.simplechat.presentation.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.domain.IResourceProvider
import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.repository.IAuthApiRepository
import com.dpgroup.simplechat.presentation.signin.model.SignInScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val authRepository: IAuthApiRepository,
    private val resourceProvider: IResourceProvider,
) : ViewModel() {

    val signInScreenStateFlow = MutableStateFlow(SignInScreenState())

    fun onInputNumber(fullNumber: String) = viewModelScope.launch {
        signInScreenStateFlow.value = SignInScreenState(loading = true)
        try {
            val isSuccess = authRepository.sendAuthCode(fullNumber).isSuccess
            if (isSuccess) {
                signInScreenStateFlow.value = SignInScreenState(showVerification = true)
            } else {
                signInScreenStateFlow.value = SignInScreenState(
                    error = resourceProvider.getString(R.string.auth_error_register_number)
                )
            }
        } catch (e: ApiException) {
            signInScreenStateFlow.value = SignInScreenState(error = e.error)
        }
    }
}