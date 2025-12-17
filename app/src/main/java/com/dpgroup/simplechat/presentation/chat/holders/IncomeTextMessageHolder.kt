package com.dpgroup.simplechat.presentation.chat.holders

import com.dpgroup.simplechat.databinding.ItemIncomeTextMessageBinding
import com.dpgroup.simplechat.domain.model.ChatMessageUi

class IncomeTextMessageHolder(
    private val binding: ItemIncomeTextMessageBinding,
    onMessageClick: (ChatMessageUi) -> Unit,
) : BaseMessageHolder(binding.root, onMessageClick) {

    override fun bindTo(message: ChatMessageUi) {
        super.bindTo(message)
        binding.message.text = message.text
    }
}