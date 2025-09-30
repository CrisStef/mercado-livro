package com.mercadolivro.mercadolivro.domain.exception

class BookNotFoundException(val value: String) : EntityNotFoundException(value) {}