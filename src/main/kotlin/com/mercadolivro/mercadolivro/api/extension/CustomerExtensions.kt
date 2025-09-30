package com.mercadolivro.mercadolivro.api.extension

import com.mercadolivro.mercadolivro.api.model.request.CustomerRequest
import com.mercadolivro.mercadolivro.api.model.request.CustomerUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.CustomerResponse
import com.mercadolivro.mercadolivro.domain.model.Customer

fun CustomerRequest.toCustomer(): Customer {
    return Customer(name = this.name!!, email = this.email!!)
}

fun Customer.toCustomerResponse(): CustomerResponse {
    return CustomerResponse(id = this.id, name = this.name, email = this.email, active = this.active)
}

fun Iterable<Customer>.toCustomerResponseList(): List<CustomerResponse> {
    return this.map { it.toCustomerResponse() }
}

fun Customer.updateWith(customer: CustomerUpdateRequest) {
    apply {
        customer.name?.let { name = it }
        customer.email?.let { email = it }
    }
}