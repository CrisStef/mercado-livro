package com.mercadolivro.mercadolivro.domain.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(value = HttpStatus.NOT_FOUND)
open class EntityNotFoundException(val ms: String) : RuntimeException(ms) {}