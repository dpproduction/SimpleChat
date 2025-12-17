package com.dpgroup.simplechat.domain.api.model

import com.google.gson.annotations.SerializedName

data class ProfileUpdateRequest(
    @SerializedName("name") val name: String? = null,
    @SerializedName("username") val username: String? = null,
    @SerializedName("birthday") val birthday: String? = null,
    @SerializedName("city") val city: String? = null,
    @SerializedName("vk") val vk: String? = null,
    @SerializedName("instagram") val instagram: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("avatar") val avatar: AvatarUploadApiModel? = null
)

data class AvatarUploadApiModel(
    @SerializedName("filename") val filename: String,
    @SerializedName("base_64") val base64: String
)
