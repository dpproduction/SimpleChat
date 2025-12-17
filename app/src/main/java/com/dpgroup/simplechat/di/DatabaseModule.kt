package com.dpgroup.simplechat.di

import android.app.Application
import androidx.room.Room
import com.dpgroup.simplechat.data.local.room.AppDatabase
import com.dpgroup.simplechat.data.local.room.dao.ChatDao
import com.dpgroup.simplechat.data.local.room.dao.UserDao
import com.dpgroup.simplechat.data.local.room.dao.MessageDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "simple_chat_db"
        ).build()
    }

    @Provides
    fun provideChatDao(db: AppDatabase): ChatDao {
        return db.chatDao()
    }

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao {
        return db.userDao()
    }

    @Provides
    fun provideMessageDao(db: AppDatabase): MessageDao {
        return db.messageDao()
    }
}
