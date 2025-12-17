package com.dpgroup.simplechat.presentation.verification

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.widget.EditText
import androidx.core.view.indices
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentVerificationBinding
import com.dpgroup.simplechat.presentation.base.BaseFragment
import com.dpgroup.simplechat.utils.enableDoubleBackToExit
import com.dpgroup.simplechat.utils.hideKeyboard
import com.dpgroup.simplechat.utils.showKeyboard
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class VerificationFragment : BaseFragment(R.layout.fragment_verification) {

    private val viewModel by viewModels<VerificationViewModel>()

    private val binding: FragmentVerificationBinding by viewBinding(FragmentVerificationBinding::bind)

    private lateinit var codeFields: List<EditText>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        enableDoubleBackToExit()
        codeFields = listOf(
            binding.etCode1,
            binding.etCode2,
            binding.etCode3,
            binding.etCode4,
            binding.etCode5,
            binding.etCode6
        )
        setupCodeInputs()
        binding.btnVerify.setOnClickListener {
            val code = codeFields.joinToString("") { it.text.toString() }
            viewModel.verifyCode(code)
            requireView().hideKeyboard()
        }
        binding.changeNumber.setOnClickListener {
            backToSignInScreen()
        }
        binding.etCode1.showKeyboard()

        viewModel.verificationScreenStateFlow.launchAndCollectInStarted { screenState ->
            when {
                screenState.showRegistration -> {
                    binding.loadingContainer.root.isVisible = false
                    showRegistrationScreen()
                }

                screenState.showChatList -> {
                    binding.loadingContainer.root.isVisible = false
                    showChatListScreen()
                }

                screenState.loading -> binding.loadingContainer.root.isVisible = true
                screenState.error != null -> {
                    binding.loadingContainer.root.isVisible = false
                    showSnackBar(screenState.error)
                }
            }
        }
    }

    private fun setupCodeInputs() {
        for (i in binding.llCode.indices) {
            codeFields[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && i < codeFields.size - 1) {
                        codeFields[i + 1].requestFocus()
                    } else if (s?.isEmpty() == true && i > 0) {
                        codeFields[i - 1].requestFocus()
                    }
                }
            })

            codeFields[i].setOnKeyListener { v, keyCode, event ->
                if (event.action == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_DEL) {
                    if (codeFields[i].text.isEmpty() && i > 0) {
                        codeFields[i - 1].text.clear()
                        codeFields[i - 1].requestFocus()
                    }
                }
                false
            }
        }
    }

    private fun backToSignInScreen() {
        findNavController().navigate(
            R.id.fragment_sign_in,
            null,
            NavOptions.Builder()
                .setPopUpTo(R.id.auth_graph, true)
                .build()
        )
    }

    private fun showRegistrationScreen() {
        val action = VerificationFragmentDirections
            .actionVerificationToRegistration(phoneNumber = viewModel.phone)
        findNavController().navigate(action)
    }

    private fun showChatListScreen() {
        val navController = findNavController()
        val newGraph = navController.navInflater.inflate(R.navigation.root_graph)
        newGraph.setStartDestination(R.id.chat_graph)
        navController.graph = newGraph
    }
}
