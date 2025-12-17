package com.dpgroup.simplechat.data.remote

import com.dpgroup.simplechat.domain.api.model.ProfileResponse
import com.dpgroup.simplechat.domain.api.model.ProfileUpdateRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT

interface UserApiService {
    @GET("/api/v1/users/me/")
    suspend fun getUserProfile(): ProfileResponse

    @PUT("/api/v1/users/me/")
    suspend fun updateUser(@Body request: ProfileUpdateRequest): ProfileResponse
}
