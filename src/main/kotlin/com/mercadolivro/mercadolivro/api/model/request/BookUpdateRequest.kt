package com.mercadolivro.mercadolivro.api.model.request

import java.math.BigDecimal

data class BookUpdateRequest (
    val name: String? = null,
    val price: BigDecimal? = null
)