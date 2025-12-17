package com.dpgroup.simplechat.domain.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "chats")
data class Chat(
    @PrimaryKey val id: Long,
    val title: String,
    val lastMessageId: Long? = null,
    val avatarUrl: String? = null,
) : Parcelable {
    @Ignore
    @IgnoredOnParcel
    var lastMessage: Message? = null
}
