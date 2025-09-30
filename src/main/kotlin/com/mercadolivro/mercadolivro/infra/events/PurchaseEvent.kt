package com.mercadolivro.mercadolivro.infra.events

import com.mercadolivro.mercadolivro.domain.model.Purchase
import org.springframework.context.ApplicationEvent

class PurchaseEvent(
    source: Any,
    val purchase: Purchase
): ApplicationEvent(source)