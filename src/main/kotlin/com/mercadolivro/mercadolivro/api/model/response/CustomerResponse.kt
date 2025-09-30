package com.mercadolivro.mercadolivro.api.model.response

data class CustomerResponse(
    val id: Long? = null,
    val name: String,
    val email: String,
    val active: Boolean
)