package com.dpgroup.simplechat.presentation.chat_list

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.FragmentChatListBinding
import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.presentation.base.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding

@AndroidEntryPoint
class ChatListFragment : BaseFragment(R.layout.fragment_chat_list) {

    private val viewModel by viewModels<ChatListViewModel>()

    private val binding: FragmentChatListBinding by viewBinding(FragmentChatListBinding::bind)

    private val adapter = ChatListAdapter {
        openChat(it)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupInsets(view)
        binding.chatsRecyclerView.adapter = this@ChatListFragment.adapter
        binding.btnProfile.setOnClickListener {
            openProfile()
        }

        viewModel.chatListScreenStateFlow.launchAndCollectInStarted { screenState ->
            binding.loadingContainer.root.isVisible = screenState.loading
            adapter.submitList(screenState.chats)
        }
    }

    private fun setupInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            return@setOnApplyWindowInsetsListener insets
        }
    }

    private fun openChat(chat: Chat) {
        val action = ChatListFragmentDirections
            .actionChatListToChatFragment(chat = chat)
        findNavController().navigate(action)
    }

    private fun openProfile() {
        val action = ChatListFragmentDirections
            .actionChatListToProfileFragment()
        findNavController().navigate(action)
    }
}