package com.mercadolivro.mercadolivro.api.model.request

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

data class PurchaseRequest(
    @field:NotNull
    @field:Positive
    val customerId: Long,

    @field:NotNull
    val bookIds: Set<Long>
)