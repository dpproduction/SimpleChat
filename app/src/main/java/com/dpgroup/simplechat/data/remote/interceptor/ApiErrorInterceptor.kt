package com.dpgroup.simplechat.data.remote.interceptor

import com.dpgroup.simplechat.R
import com.dpgroup.simplechat.domain.IResourceProvider
import com.dpgroup.simplechat.domain.api.exception.ApiException
import com.dpgroup.simplechat.domain.api.exception.GeneralErrorResponse
import com.dpgroup.simplechat.domain.api.exception.ValidationErrorResponse
import com.dpgroup.simplechat.domain.usecase.ILogoutUseCase
import okhttp3.Interceptor
import okhttp3.Response
import com.google.gson.Gson
import kotlinx.coroutines.runBlocking
import java.io.IOException
import java.net.HttpURLConnection
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiErrorInterceptor @Inject constructor(
    private val logoutUseCase: ILogoutUseCase,
    private val resourceProvider: IResourceProvider,
) : Interceptor {
    private val gson = Gson()

    @Throws(IOException::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        return try {
            val response = chain.proceed(request)

            if (!response.isSuccessful) {
                val bodyString = response.body?.string() ?: ""
                val errorMessage = when (response.code) {
                    422 -> {
                        try {
                            val validationError = gson.fromJson(bodyString, ValidationErrorResponse::class.java)
                            validationError.detail.joinToString(", ") { it.msg }
                        } catch (_: Throwable) {
                            resourceProvider.getString(R.string.error_validation)
                        }
                    }

                    HttpURLConnection.HTTP_UNAUTHORIZED -> {
                        runBlocking { logoutUseCase.invoke() }
                        resourceProvider.getString(R.string.error_auth)
                    }

                    else -> {
                        try {
                            val generalError = gson.fromJson(bodyString, GeneralErrorResponse::class.java)
                            generalError.detail.message
                        } catch (_: Throwable) {
                            resourceProvider.getString(R.string.error_network_general)
                        }
                    }
                }
                throw ApiException(errorMessage, response.code)
            }

            response
        } catch (e: ApiException) {
            throw e
        } catch (_: IOException) {
            throw ApiException(resourceProvider.getString(R.string.error_network_general), null)
        }
    }
}
