package com.dpgroup.simplechat.domain.api.model

import com.google.gson.annotations.SerializedName

data class SendAuthCodeResponse(@SerializedName("is_success") val isSuccess: Boolean)