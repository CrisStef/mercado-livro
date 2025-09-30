package com.mercadolivro.mercadolivro.domain.repository

import com.mercadolivro.mercadolivro.domain.model.Customer
import org.springframework.data.repository.CrudRepository

interface CustomerRepository : CrudRepository<Customer, Long> {
    fun findByNameContainingIgnoreCase(name: String): List<Customer>
    fun existsByEmail(email: String): Boolean
}