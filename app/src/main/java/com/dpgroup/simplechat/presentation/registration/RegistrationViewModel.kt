package com.dpgroup.simplechat.presentation.registration

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dpgroup.simplechat.domain.usecase.IRegistrationUseCase
import com.dpgroup.simplechat.presentation.registration.model.RegistrationScreenState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val registrationUseCase: IRegistrationUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    val phone: String = savedStateHandle["phoneNumber"] ?: throw RuntimeException("Empty argument")

    val registrationScreenStateFlow = MutableStateFlow(RegistrationScreenState())

    fun register(name: String, username: String) = viewModelScope.launch {
        registrationScreenStateFlow.value = RegistrationScreenState(loading = true)
        val result = registrationUseCase.invoke(phone, name, username)
        when {
            result.error != null -> RegistrationScreenState(error = result.error)
            else -> RegistrationScreenState(showChatList = true)
        }.let {
            registrationScreenStateFlow.value = it
        }
    }
}