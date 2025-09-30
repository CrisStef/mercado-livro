package com.mercadolivro.mercadolivro.api.extension

import com.mercadolivro.mercadolivro.api.model.request.BookRequest
import com.mercadolivro.mercadolivro.api.model.request.BookUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.BookResponse
import com.mercadolivro.mercadolivro.domain.model.Book
import com.mercadolivro.mercadolivro.domain.model.Customer
import org.springframework.data.domain.Page

fun BookRequest.toBook(customer: Customer): Book {
    return Book(
        name = this.name!!,
        price = this.price!!,
        customer = customer
    )
}

fun Book.toBookResponse(): BookResponse {
    return BookResponse(
        id = this.id,
        name = this.name,
        status = this.status,
        price = this.price,
        customer = this.customer
    )
}

fun Page<Book>.toBookResponsePage(): Page<BookResponse> = this.map { it.toBookResponse() }

fun Book.updateWith(book: BookUpdateRequest) {
    apply {
        book.name?.let { name = it }
        book.price?.let { price = it }
    }
}