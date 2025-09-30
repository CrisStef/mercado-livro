package com.mercadolivro.mercadolivro.domain.exception

class CustomerNotFoundException(val value: String) : EntityNotFoundException(value) {}