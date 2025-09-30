package com.mercadolivro.mercadolivro.infra.events

import com.mercadolivro.mercadolivro.domain.service.BookService
import com.mercadolivro.mercadolivro.domain.service.PurchaseServer
import org.springframework.context.event.EventListener
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class UpdateSoldBookListener(
    private val bookService: BookService
) {
    @Async
    @EventListener
    fun listen(purchaseEvent: PurchaseEvent) {
        bookService.purchase(purchaseEvent.purchase.books)
    }
}