package com.dpgroup.simplechat.presentation.chat

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentChatBinding
import com.dpgroup.simplechat.presentation.base.BaseFragment
import com.dpgroup.simplechat.utils.launchWhenResumed
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding
import kotlin.getValue

@AndroidEntryPoint
class ChatFragment : BaseFragment(R.layout.fragment_chat) {

    private val viewModel by viewModels<ChatViewModel>()

    private val binding: FragmentChatBinding by viewBinding(FragmentChatBinding::bind)

    private val adapter = MessagesListAdapter {
        // todo click message
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupInsets(view)
        binding.messagesRecyclerView.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                RecyclerView.VERTICAL,
                true
            )
            adapter = this@ChatFragment.adapter
        }
        binding.toolbar.title = viewModel.chat.title

        binding.btnSend.setOnClickListener {
            val message = binding.inputMessage.text?.trim()?.toString()
            if (!message.isNullOrEmpty()) {
                viewModel.postMessage(message)
                binding.inputMessage.text = null
            }
        }

        viewModel.chatScreenStateFlow.launchAndCollectInStarted { screenState ->
            binding.loadingContainer.root.isVisible = screenState.loading
            adapter.submitList(screenState.messages) {
                launchWhenResumed {
                    binding.messagesRecyclerView.smoothScrollToPosition(0)
                }
            }
        }
    }

    private fun setupInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            val bottomInset = maxOf(ime.bottom, systemBars.bottom)
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                bottomInset
            )
            return@setOnApplyWindowInsetsListener insets
        }
    }
}