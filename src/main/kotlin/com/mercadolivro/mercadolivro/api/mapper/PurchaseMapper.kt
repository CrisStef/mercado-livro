package com.mercadolivro.mercadolivro.api.mapper

import com.mercadolivro.mercadolivro.api.model.request.PurchaseRequest
import com.mercadolivro.mercadolivro.domain.model.Purchase
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import com.mercadolivro.mercadolivro.domain.service.BookService
import com.mercadolivro.mercadolivro.domain.service.CustomerService
import org.springframework.stereotype.Component

@Component
class PurchaseMapper(
    private val bookService: BookService,
    private val customerService: CustomerService
) {
    fun toPurchase(request: PurchaseRequest): Purchase {
        val customer = customerService.findById(request.customerId)
        val books = bookService.findAllByIdsAndStatus(request.bookIds, BookStatus.ATIVO)

        return Purchase(
            customer = customer,
            books = books.toMutableList(),
            price = books.sumOf { it.price }
        )
    }
}