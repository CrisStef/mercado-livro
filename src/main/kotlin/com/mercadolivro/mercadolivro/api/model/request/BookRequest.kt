package com.mercadolivro.mercadolivro.api.model.request

import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

data class BookRequest (
    @field:NotEmpty
    val name: String? = null,
    @field:NotNull
    val price: BigDecimal? = null,
    @field:NotNull
    val customerId: Long? = null
)