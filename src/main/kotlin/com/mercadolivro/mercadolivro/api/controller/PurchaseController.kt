package com.mercadolivro.mercadolivro.api.controller

import com.mercadolivro.mercadolivro.api.model.request.PurchaseRequest
import com.mercadolivro.mercadolivro.domain.service.PurchaseServer
import org.springframework.web.bind.annotation.RequestBody
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("purchases")
class PurchaseController(
    val purchaseServer: PurchaseServer
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun purchase(@RequestBody @Valid purchase: PurchaseRequest) {
        purchaseServer.create(purchase)
    }
}