package com.mercadolivro.mercadolivro.domain.service

import com.mercadolivro.mercadolivro.api.exceptionhandler.Errors
import com.mercadolivro.mercadolivro.api.extension.toCustomer
import com.mercadolivro.mercadolivro.api.extension.toCustomerResponse
import com.mercadolivro.mercadolivro.api.extension.toCustomerResponseList
import com.mercadolivro.mercadolivro.api.extension.updateWith
import com.mercadolivro.mercadolivro.api.model.request.CustomerRequest
import com.mercadolivro.mercadolivro.api.model.request.CustomerUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.CustomerResponse
import com.mercadolivro.mercadolivro.domain.exception.CustomerNotFoundException
import com.mercadolivro.mercadolivro.domain.model.Customer
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.PathVariable
import com.mercadolivro.mercadolivro.domain.repository.CustomerRepository
import jakarta.transaction.Transactional

@Service
class CustomerService(
    val bookService: BookService,
    val customerRepository: CustomerRepository
) {
    fun findAll(name: String?): List<CustomerResponse> {
        return (name?.let {
            customerRepository.findByNameContainingIgnoreCase(it)

        } ?: customerRepository.findAll())
            .toCustomerResponseList()
    }

    fun getById(id: Long): CustomerResponse {
        return findById(id).toCustomerResponse()
    }

    @Transactional
    fun create(customer: CustomerRequest): CustomerResponse {
        return customerRepository.save(customer.toCustomer())
                .toCustomerResponse()
    }

    @Transactional
    fun alter(id: Long, customer: CustomerUpdateRequest): CustomerResponse {
        val currentCustomer: Customer = findById(id)

        currentCustomer.updateWith(customer)

        return currentCustomer.toCustomerResponse()
    }

    @Transactional
    fun remove(id: Long) {
        val customer = findById(id)
        customer.active = false
        bookService.deleteByCustomer(customer.id!!)
    }

    fun findById(id: Long): Customer {
        return customerRepository.findById(id).orElseThrow { CustomerNotFoundException(Errors.ERR1101.message.format(id)) }
    }

    fun emailAvailable(email: String): Boolean {
        return !customerRepository.existsByEmail(email)
    }
}