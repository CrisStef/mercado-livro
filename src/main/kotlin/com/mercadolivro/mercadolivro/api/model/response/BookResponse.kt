package com.mercadolivro.mercadolivro.api.model.response

import com.mercadolivro.mercadolivro.domain.model.Customer
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import java.math.BigDecimal

data class BookResponse(
    val id: Long?,
    val name: String,
    val status: BookStatus?,
    val price: BigDecimal,
    val customer: Customer?,
)