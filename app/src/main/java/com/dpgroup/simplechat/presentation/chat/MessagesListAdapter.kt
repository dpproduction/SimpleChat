package com.dpgroup.simplechat.presentation.chat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.dpgroup.simplechat.databinding.ItemIncomeTextMessageBinding
import com.dpgroup.simplechat.databinding.ItemMyTextMessageBinding
import com.dpgroup.simplechat.domain.model.ChatMessageUi
import com.dpgroup.simplechat.presentation.chat.holders.BaseMessageHolder
import com.dpgroup.simplechat.presentation.chat.holders.IncomeTextMessageHolder
import com.dpgroup.simplechat.presentation.chat.holders.MyTextMessageHolder

class MessagesListAdapter(
    private val onMessageClick: (ChatMessageUi) -> Unit,
) : RecyclerView.Adapter<BaseMessageHolder>() {

    private val differ = AsyncListDiffer(this, DiffCallback())

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): BaseMessageHolder {
        return if (viewType == HOLDER_TYPE_MY_TEXT_MSG) {
            val binding = ItemMyTextMessageBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            MyTextMessageHolder(binding, onMessageClick)
        } else {
            val binding = ItemIncomeTextMessageBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            IncomeTextMessageHolder(binding, onMessageClick)
        }
    }

    override fun onBindViewHolder(holder: BaseMessageHolder, position: Int) {
        holder.bindTo(differ.currentList[position])
    }

    override fun getItemCount(): Int = differ.currentList.size

    override fun getItemViewType(position: Int): Int {
        return if (differ.currentList[position].isMine) {
            HOLDER_TYPE_MY_TEXT_MSG
        } else {
            HOLDER_TYPE_INC_TEXT_MSG
        }
    }

    fun submitList(list: List<ChatMessageUi>, callback: () -> Unit) {
        differ.submitList(list, callback)
    }

    private class DiffCallback : DiffUtil.ItemCallback<ChatMessageUi>() {

        override fun areItemsTheSame(
            oldItem: ChatMessageUi,
            newItem: ChatMessageUi,
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: ChatMessageUi,
            newItem: ChatMessageUi,
        ): Boolean = oldItem == newItem
    }

    private companion object {
        const val HOLDER_TYPE_MY_TEXT_MSG = 1
        const val HOLDER_TYPE_INC_TEXT_MSG = 2
    }
}
