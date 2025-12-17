package com.dpgroup.simplechat.data.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dpgroup.simplechat.data.local.room.dao.ChatDao
import com.dpgroup.simplechat.data.local.room.dao.MessageDao
import com.dpgroup.simplechat.data.local.room.dao.UserDao
import com.dpgroup.simplechat.domain.model.Chat
import com.dpgroup.simplechat.domain.model.Message
import com.dpgroup.simplechat.domain.model.User

@Database(
    entities = [User::class,
        Chat::class,
        Message::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao
}
