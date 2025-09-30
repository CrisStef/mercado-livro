package com.mercadolivro.mercadolivro.infra.specification

import com.mercadolivro.mercadolivro.domain.model.Book
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import org.springframework.data.jpa.domain.Specification


object BookSpecs {

    fun filterBy(name: String?, status: BookStatus?): Specification<Book>? {
        return listOfNotNull(
            name?.let { hasName(it) },
            status?.let { hasStatus(it) }
        ).reduceOrNull { acc, spec -> acc.and(spec) }
    }

    private fun hasName(name: String?): Specification<Book>? =
        name?.let {
            Specification { root, _, cb ->
                cb.like(cb.lower(root.get("name")), "%${it.lowercase()}%")
            }
        }

    private fun hasStatus(status: BookStatus?): Specification<Book>? =
        status?.let {
            Specification { root, _, cb ->
                cb.equal(root.get<BookStatus>("status"), it)
            }
        }
}