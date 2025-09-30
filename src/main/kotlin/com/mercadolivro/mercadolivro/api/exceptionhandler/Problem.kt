package com.mercadolivro.mercadolivro.api.exceptionhandler

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonInclude.Include
import java.time.OffsetDateTime

@JsonInclude(Include.NON_NULL)
data class Problem(
    val status: Int?,
    val title: String? = null,
    val detail: String? = null,
    val message: String? = null,
    val timestamp: OffsetDateTime? = null,
    val objects: List<Field>? = null
) {
    @JsonInclude(Include.NON_NULL)
    data class Field(
        val name: String?,
        val userMessage: String?
    )
}