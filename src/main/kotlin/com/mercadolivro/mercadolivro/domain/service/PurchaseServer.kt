package com.mercadolivro.mercadolivro.domain.service

import com.mercadolivro.mercadolivro.api.mapper.PurchaseMapper
import com.mercadolivro.mercadolivro.api.model.request.PurchaseRequest
import com.mercadolivro.mercadolivro.domain.model.Purchase
import com.mercadolivro.mercadolivro.domain.repository.PurchaseRepository
import com.mercadolivro.mercadolivro.infra.events.PurchaseEvent
import jakarta.transaction.Transactional
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Service

@Service
class PurchaseServer(
    val purchaseRepository: PurchaseRepository,
    val purchaseMapper: PurchaseMapper,
    private val applicationEventPublisher: ApplicationEventPublisher
) {
    @Transactional
    fun create(request: PurchaseRequest) {
        val purchase = purchaseRepository.save(
            purchaseMapper.toPurchase(request)
        )

        applicationEventPublisher.publishEvent(PurchaseEvent(this, purchase))
    }

    fun update(purchase: Purchase) {
        purchaseRepository.save(purchase)
    }
}