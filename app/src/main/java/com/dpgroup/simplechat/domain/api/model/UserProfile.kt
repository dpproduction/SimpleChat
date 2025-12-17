package com.dpgroup.simplechat.domain.api.model

import com.google.gson.annotations.SerializedName

data class ProfileResponse(
    @SerializedName("profile_data") val profileData: ProfileApiModel,
)

data class ProfileApiModel(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("username") val username: String,
    @SerializedName("birthday") val birthday: String?,
    @SerializedName("city") val city: String?,
    @SerializedName("vk") val vk: String?,
    @SerializedName("instagram") val instagram: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("avatar") val avatar: String?,
    @SerializedName("last") val last: String,
    @SerializedName("online") val online: Boolean,
    @SerializedName("created") val created: String,
    @SerializedName("phone") val phone: String?,
    @SerializedName("completed_task") val completedTask: Int,
    @SerializedName("avatars") val avatars: AvatarsApiModel?,
)

data class AvatarsApiModel(
    @SerializedName("avatar") val avatar: String?,
    @SerializedName("bigAvatar") val bigAvatar: String?,
    @SerializedName("miniAvatar") val miniAvatar: String?
)
