package com.mercadolivro.mercadolivro.domain.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
open class BusinessException(ms: String): RuntimeException(ms){}