package com.dpgroup.simplechat.di

import android.app.Application
import android.content.ContentResolver
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.dpgroup.simplechat.data.coroutine.CoroutineDispatchers
import com.dpgroup.simplechat.data.remote.IBaseUrlProvider
import com.dpgroup.simplechat.domain.IResourceProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class AppModule {

    @Provides
    @Singleton
    fun provideResourceProvider(application: Application): IResourceProvider = object : IResourceProvider {
        override fun getString(resId: Int): String = application.getString(resId)
        override fun getContentResolver(): ContentResolver = application.contentResolver
    }

    @Provides
    @Singleton
    fun provideCoroutineDispatchers(): CoroutineDispatchers = CoroutineDispatchers()

    @Provides
    @Singleton
    fun provideEncryptedSharedPreferences(application: Application): SharedPreferences {
        val masterKey = MasterKey.Builder(application)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        return EncryptedSharedPreferences.create(
            application,
            PREFS_FILE,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    @Provides
    @Singleton
    fun provideBaseUrlProvider(): IBaseUrlProvider = object : IBaseUrlProvider{
        override fun getBaseUrl(): String = BASE_URL
    }

    private companion object {
        const val PREFS_FILE = "secure_prefs"
        const val BASE_URL = "https://plannerok.ru/"
    }
}