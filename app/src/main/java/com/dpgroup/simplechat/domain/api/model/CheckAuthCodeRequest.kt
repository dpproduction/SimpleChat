package com.dpgroup.simplechat.domain.api.model

import com.google.gson.annotations.SerializedName

data class CheckAuthCodeRequest(
    @SerializedName("phone") val phone: String,
    @SerializedName("code") val code: String,
)