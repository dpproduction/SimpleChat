package com.dpgroup.simplechat.di

import com.dpgroup.simplechat.data.usecase.GetChatListUseCase
import com.dpgroup.simplechat.data.usecase.GetMessagesUseCase
import com.dpgroup.simplechat.data.usecase.GetUserProfileUseCase
import com.dpgroup.simplechat.data.usecase.LogoutUseCase
import com.dpgroup.simplechat.data.usecase.PostMessageUseCase
import com.dpgroup.simplechat.data.usecase.RefreshTokenUseCase
import com.dpgroup.simplechat.data.usecase.RegistrationUseCase
import com.dpgroup.simplechat.data.usecase.UpdateUserProfileUseCase
import com.dpgroup.simplechat.data.usecase.VerificationUseCase
import com.dpgroup.simplechat.domain.usecase.IGetChatListUseCase
import com.dpgroup.simplechat.domain.usecase.IGetMessagesUseCase
import com.dpgroup.simplechat.domain.usecase.IGetUserProfileUseCase
import com.dpgroup.simplechat.domain.usecase.ILogoutUseCase
import com.dpgroup.simplechat.domain.usecase.IPostMessageUseCase
import com.dpgroup.simplechat.domain.usecase.IRefreshTokenUseCase
import com.dpgroup.simplechat.domain.usecase.IRegistrationUseCase
import com.dpgroup.simplechat.domain.usecase.IUpdateUserProfileUseCase
import com.dpgroup.simplechat.domain.usecase.IVerificationUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface UseCaseModule {
    @Binds
    fun bindVerificationUseCase(impl: VerificationUseCase): IVerificationUseCase

    @Binds
    fun bindRegistrationUseCase(impl: RegistrationUseCase): IRegistrationUseCase

    @Binds
    fun bindLogoutUseCase(impl: LogoutUseCase): ILogoutUseCase

    @Binds
    fun bindGetChatListUseCase(impl: GetChatListUseCase): IGetChatListUseCase

    @Binds
    fun bindGetMessagesUseCase(impl: GetMessagesUseCase): IGetMessagesUseCase

    @Binds
    fun bindPostMessageUseCase(impl: PostMessageUseCase): IPostMessageUseCase

    @Binds
    fun bindRefreshTokenUseCase(impl: RefreshTokenUseCase): IRefreshTokenUseCase

    @Binds
    fun bindGetUserProfileUseCase(impl: GetUserProfileUseCase): IGetUserProfileUseCase

    @Binds
    fun bindUpdateUserProfileUseCase(impl: UpdateUserProfileUseCase): IUpdateUserProfileUseCase
}