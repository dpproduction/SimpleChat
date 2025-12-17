package com.dpgroup.simplechat.presentation.chat.holders

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.dpgroup.simplechat.domain.model.ChatMessageUi

abstract class BaseMessageHolder(
    private val view: View,
    private val onMessageClick: (ChatMessageUi) -> Unit,
) : RecyclerView.ViewHolder(view) {

    open fun bindTo(message: ChatMessageUi) {
        view.setOnClickListener {
            onMessageClick(message)
        }
    }
}