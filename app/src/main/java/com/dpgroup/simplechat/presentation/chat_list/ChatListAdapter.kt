package com.dpgroup.simplechat.presentation.chat_list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.databinding.ItemChatBinding
import com.dpgroup.simplechat.domain.model.Chat

class ChatListAdapter(
    private val onChatClick: (Chat) -> Unit,
) : RecyclerView.Adapter<ChatListAdapter.ChatViewHolder>() {

    private var chatList: List<Chat> = emptyList()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ChatViewHolder {
        val binding = ItemChatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding, onChatClick)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bindTo(chatList[position])
    }

    override fun getItemCount(): Int = chatList.size

    fun submitList(list: List<Chat>) {
        chatList = list
        notifyDataSetChanged()
    }

    class ChatViewHolder(
        private val binding: ItemChatBinding,
        private val onChatClick: (Chat) -> Unit,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bindTo(chat: Chat) {
            binding.chatTitleTextView.text = chat.title
            binding.lastMessageTextView.text = chat.lastMessage?.text
                ?: itemView.context.getString(R.string.chat_no_last_message)

            Glide.with(binding.avatarImageView.context)
                .load(chat.avatarUrl)
                .into(binding.avatarImageView)

            binding.root.setOnClickListener {
                onChatClick(chat)
            }
        }
    }
}
