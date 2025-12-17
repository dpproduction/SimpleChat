package com.dpgroup.simplechat.presentation.chat.holders

import com.dpgroup.simplechat.databinding.ItemMyTextMessageBinding
import com.dpgroup.simplechat.domain.model.ChatMessageUi

class MyTextMessageHolder(
    private val binding: ItemMyTextMessageBinding,
    onMessageClick: (ChatMessageUi) -> Unit,
) : BaseMessageHolder(binding.root, onMessageClick) {

    override fun bindTo(message: ChatMessageUi) {
        super.bindTo(message)
        binding.message.text = message.text
    }
}