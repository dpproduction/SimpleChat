package com.dpgroup.simplechat.data.local.room.dao

import androidx.room.*
import com.dpgroup.simplechat.domain.model.Chat
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {

    @Query("SELECT * FROM chats ORDER BY id DESC")
    fun getAllChats(): Flow<List<Chat>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChat(chat: Chat)

    @Query("UPDATE chats SET lastMessageId = :lastMessageId WHERE id = :chatId")
    suspend fun updateLastMessageId(
        chatId: Long,
        lastMessageId: Long?
    )

    @Delete
    suspend fun deleteChat(chat: Chat)
}
