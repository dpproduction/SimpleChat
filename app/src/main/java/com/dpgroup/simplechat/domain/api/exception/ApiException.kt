package com.dpgroup.simplechat.domain.api.exception

import java.io.IOException

class ApiException(val error: String, val code: Int?) : IOException(error)
