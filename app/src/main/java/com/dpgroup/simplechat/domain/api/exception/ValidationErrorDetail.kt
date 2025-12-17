package com.dpgroup.simplechat.domain.api.exception

data class ValidationErrorDetail(
    val loc: List<String>,
    val msg: String,
    val type: String
)