package com.dpgroup.simplechat.presentation.verification

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.domain.usecase.IVerificationUseCase
import com.dpgroup.simplechat.presentation.verification.model.VerificationScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VerificationViewModel @Inject constructor(
    private val verificationUseCase: IVerificationUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val phone: String = savedStateHandle["phoneNumber"] ?: throw RuntimeException("Empty argument")

    val verificationScreenStateFlow = MutableStateFlow(VerificationScreenState())

    fun verifyCode(code: String) = viewModelScope.launch {
        verificationScreenStateFlow.value = VerificationScreenState(loading = true)
        val result = verificationUseCase.invoke(phone, code)
        when {
            result.error != null -> VerificationScreenState(error = result.error)
            result.isUserExists -> VerificationScreenState(showChatList = true)
            else -> VerificationScreenState(showRegistration = true)
        }.let {
            verificationScreenStateFlow.value = it
        }
    }
}