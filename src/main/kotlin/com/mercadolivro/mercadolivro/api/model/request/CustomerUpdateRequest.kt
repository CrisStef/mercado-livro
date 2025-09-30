package com.mercadolivro.mercadolivro.api.model.request

data class CustomerUpdateRequest(
    val name: String? = null,
    val email: String? = null
)