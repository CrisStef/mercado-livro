package com.mercadolivro.mercadolivro.infra.events

import com.mercadolivro.mercadolivro.domain.service.PurchaseServer
import org.springframework.context.event.EventListener
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class GenerateNfeListener(
    private val purchaseServer: PurchaseServer
) {
    @Async
    @EventListener
    fun listen(purchaseEvent: PurchaseEvent) {
        val nfe = UUID.randomUUID().toString()
        val purchase = purchaseEvent.purchase.copy(nfe = nfe)
        purchaseServer.update(purchase)
    }
}