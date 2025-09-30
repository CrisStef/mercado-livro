package com.mercadolivro.mercadolivro.api.controller

import com.mercadolivro.mercadolivro.api.model.request.BookRequest
import com.mercadolivro.mercadolivro.api.model.request.BookUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.BookResponse
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import com.mercadolivro.mercadolivro.domain.service.BookService
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.http.HttpStatus
import org.springframework.data.domain.Pageable
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("books")
class BookController(
    val bookService: BookService
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @RequestBody @Valid customer: BookRequest): BookResponse {
        return bookService.create(customer)
    }

    @GetMapping
    fun findAll(
        pageable: Pageable,
        @RequestParam name: String?,
        @RequestParam status: BookStatus?): Page<BookResponse> {
        return bookService.findBookByFilter(name, status, pageable)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): BookResponse {
        return bookService.getById(id)
    }

    @PutMapping("/{id}")
    fun alter(@PathVariable id: Long, @RequestBody @Valid book: BookUpdateRequest): BookResponse {
        return bookService.alter(id, book)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun remove(@PathVariable id: Long) {
        bookService.remove(id)
    }
}