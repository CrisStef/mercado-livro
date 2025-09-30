package com.mercadolivro.mercadolivro.domain.exception

class BookNotActiveException(private val ms: String) : BusinessException(ms) {}