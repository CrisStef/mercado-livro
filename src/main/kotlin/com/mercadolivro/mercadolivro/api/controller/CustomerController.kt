package com.mercadolivro.mercadolivro.api.controller

import com.mercadolivro.mercadolivro.api.model.request.CustomerRequest
import com.mercadolivro.mercadolivro.api.model.request.CustomerUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.CustomerResponse
import com.mercadolivro.mercadolivro.domain.service.CustomerService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("customers")
class CustomerController(
    val customerService: CustomerService
) {

    @GetMapping
    fun findAll(@RequestParam name: String?): List<CustomerResponse> {
        return customerService.findAll(name)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): CustomerResponse {
        return customerService.getById(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody @Valid customer: CustomerRequest): CustomerResponse {
        return customerService.create(customer)
    }

    @PutMapping("/{id}")
    fun alter(@PathVariable id: Long, @RequestBody @Valid customer: CustomerUpdateRequest): CustomerResponse {
        return customerService.alter(id, customer)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun remove(@PathVariable id: Long) {
        customerService.remove(id)
    }
}