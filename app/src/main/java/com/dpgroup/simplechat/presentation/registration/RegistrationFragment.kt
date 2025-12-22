package com.dpgroup.simplechat.presentation.registration

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentRegistrationBinding
import com.dpgroup.simplechat.presentation.base.BaseFragment
import com.dpgroup.simplechat.utils.enableDoubleBackToExit
import com.dpgroup.simplechat.utils.hideKeyboard
import com.dpgroup.simplechat.utils.showKeyboard
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding
import kotlin.getValue

@AndroidEntryPoint
class RegistrationFragment : BaseFragment(R.layout.fragment_registration) {

    private val viewModel by viewModels<RegistrationViewModel>()

    private val binding: FragmentRegistrationBinding by viewBinding(FragmentRegistrationBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        enableDoubleBackToExit()
        binding.etPhone.setText(viewModel.phone)
        binding.etName.doOnTextChanged { text, _, _, _ ->
            if (!text.isNullOrEmpty()) {
                binding.tilName.error = null
            }
        }
        binding.etUsername.doOnTextChanged { text, _, _, _ ->
            if (!text.isNullOrEmpty()) {
                binding.tilUsername.error = null
            }
        }
        binding.etName.showKeyboard()

        binding.btnContinue.setOnClickListener {
            val name = binding.etName.text?.trim()
            val userName = binding.etUsername.text?.trim()
            if (validateFields(name, userName)) {
                requireView().hideKeyboard()
                viewModel.register(name.toString(), userName.toString())
            }
        }

        viewModel.registrationScreenStateFlow.launchAndCollectInStarted { screenState ->
            when {
                screenState.error != null -> {
                    binding.loadingContainer.root.isVisible = false
                    showSnackBar(screenState.error)
                }

                screenState.loading -> binding.loadingContainer.root.isVisible = true

                screenState.showChatList -> {
                    binding.loadingContainer.root.isVisible = false
                    showChatList()
                }
            }
        }
    }

    private fun validateFields(name: CharSequence?, userName: CharSequence?): Boolean {
        if (name.isNullOrEmpty()) {
            binding.tilName.error = getString(R.string.error_field_empty)
            return false
        }
        if (userName.isNullOrEmpty()) {
            binding.tilUsername.error = getString(R.string.error_field_empty)
            return false
        }
        return true
    }

    private fun showChatList() {
        findNavController().navigate(
            R.id.chat_graph,
            null,
            NavOptions.Builder()
                .setPopUpTo(R.id.root_graph, inclusive = true)
                .build()
        )
    }
}