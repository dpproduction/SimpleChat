package com.dpgroup.simplechat.domain.api.exception

data class GeneralErrorResponse(
    val detail: Detail,
)

data class Detail(
    val message: String,
)