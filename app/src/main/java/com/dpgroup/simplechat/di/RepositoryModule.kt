package com.dpgroup.simplechat.di

import com.dpgroup.simplechat.data.local.ChatRepository
import com.dpgroup.simplechat.data.local.TokenRepository
import com.dpgroup.simplechat.data.local.UserLocalRepository
import com.dpgroup.simplechat.data.remote.AuthApiRepository
import com.dpgroup.simplechat.data.remote.UserApiRepository
import com.dpgroup.simplechat.domain.repository.IAuthApiRepository
import com.dpgroup.simplechat.domain.repository.IChatRepository
import com.dpgroup.simplechat.domain.repository.ITokenRepository
import com.dpgroup.simplechat.domain.repository.IUserApiRepository
import com.dpgroup.simplechat.domain.repository.IUserLocalRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindAuthApiRepository(impl: AuthApiRepository): IAuthApiRepository

    @Binds
    fun bindUserApiRepository(impl: UserApiRepository): IUserApiRepository

    @Binds
    fun bindTokenRepository(impl: TokenRepository): ITokenRepository

    @Binds
    fun bindUserRepository(impl: UserLocalRepository): IUserLocalRepository

    @Binds
    fun bindChatRepository(impl: ChatRepository): IChatRepository
}