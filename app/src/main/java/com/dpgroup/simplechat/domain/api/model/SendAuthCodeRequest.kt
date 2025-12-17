package com.dpgroup.simplechat.domain.api.model

import com.google.gson.annotations.SerializedName

data class SendAuthCodeRequest(@SerializedName("phone") val phone: String)