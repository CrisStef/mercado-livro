package com.mercadolivro.mercadolivro.domain.repository

import com.mercadolivro.mercadolivro.domain.model.Purchase
import org.springframework.data.repository.CrudRepository

interface PurchaseRepository : CrudRepository<Purchase, Long> {}