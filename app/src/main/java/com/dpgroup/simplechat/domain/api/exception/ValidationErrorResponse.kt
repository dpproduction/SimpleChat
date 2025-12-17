package com.dpgroup.simplechat.domain.api.exception

data class ValidationErrorResponse(
    val detail: List<ValidationErrorDetail>
)