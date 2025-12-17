package com.dpgroup.simplechat.di

import com.dpgroup.simplechat.BuildConfig
import com.dpgroup.simplechat.data.remote.AuthApiService
import com.dpgroup.simplechat.data.remote.IBaseUrlProvider
import com.dpgroup.simplechat.data.remote.UserApiService
import com.dpgroup.simplechat.data.remote.interceptor.AccessTokenInterceptor
import com.dpgroup.simplechat.data.remote.interceptor.ApiErrorInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class ApiModule {

    @Provides
    @Singleton
    fun provideAuthApi(
        baseUrlProvider: IBaseUrlProvider,
        apiErrorInterceptor: ApiErrorInterceptor,
    ): AuthApiService {
        val retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(baseUrlProvider.getBaseUrl())
            .addConverterFactory(GsonConverterFactory.create())
            .client(getHttpClient(listOf(apiErrorInterceptor)))
            .build()

        return retrofit.create(AuthApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideUserApi(
        baseUrlProvider: IBaseUrlProvider,
        accessTokenInterceptor: AccessTokenInterceptor,
        apiErrorInterceptor: ApiErrorInterceptor,
    ): UserApiService {
        val retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(baseUrlProvider.getBaseUrl())
            .addConverterFactory(GsonConverterFactory.create())
            .client(getHttpClient(listOf(apiErrorInterceptor, accessTokenInterceptor)))
            .build()

        return retrofit.create(UserApiService::class.java)
    }

    private fun getHttpClient(list: List<Interceptor>): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .connectTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
            .pingInterval(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor).apply {
                list.forEach {
                    addInterceptor(it)
                }
            }
            .build()
    }

    private companion object {
        const val DEFAULT_TIMEOUT = 15L
    }
}