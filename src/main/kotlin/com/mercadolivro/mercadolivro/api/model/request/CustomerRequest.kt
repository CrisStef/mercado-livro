package com.mercadolivro.mercadolivro.api.model.request

import com.mercadolivro.mercadolivro.core.validation.EmailAvailable
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotEmpty

data class CustomerRequest(
    @field:NotEmpty
    val name: String? = null,
    @field:EmailAvailable
    @field:Email
    val email: String? = null
)