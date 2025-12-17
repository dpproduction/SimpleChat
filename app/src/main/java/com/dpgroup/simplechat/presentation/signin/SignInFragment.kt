package com.dpgroup.simplechat.presentation.signin

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentSignInBinding
import com.dpgroup.simplechat.presentation.base.BaseFragment
import com.dpgroup.simplechat.utils.enableDoubleBackToExit
import com.dpgroup.simplechat.utils.hideKeyboard
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class SignInFragment : BaseFragment(R.layout.fragment_sign_in) {

    private val viewModel by viewModels<SignInViewModel>()

    private val binding: FragmentSignInBinding by viewBinding(FragmentSignInBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        enableDoubleBackToExit()
        binding.countryCodePicker.setAutoDetectedCountry(true)
        binding.countryCodePicker.registerCarrierNumberEditText(binding.editPhone)
        binding.btnContinue.setOnClickListener {
            requireView().hideKeyboard()
            val isValid = binding.countryCodePicker.isValidFullNumber
            if (isValid) {
                viewModel.onInputNumber(binding.countryCodePicker.fullNumberWithPlus)
            } else {
                showSnackBar(getString(R.string.auth_wrong_number_format))
            }
        }

        viewModel.signInScreenStateFlow.launchAndCollectInStarted { screenState ->
            when {
                screenState.showVerification -> {
                    binding.loadingContainer.root.isVisible = false
                    showVerificationScreen()
                }

                screenState.loading -> binding.loadingContainer.root.isVisible = true
                screenState.error != null -> {
                    binding.loadingContainer.root.isVisible = false
                    showSnackBar(screenState.error)
                }
            }
        }
    }

    private fun showVerificationScreen() {
        val action = SignInFragmentDirections
            .actionSignInToVerification(phoneNumber = binding.countryCodePicker.fullNumberWithPlus)
        findNavController().navigate(action)
    }
}
