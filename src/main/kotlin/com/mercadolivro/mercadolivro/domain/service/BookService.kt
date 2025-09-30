package com.mercadolivro.mercadolivro.domain.service

import com.mercadolivro.mercadolivro.api.exceptionhandler.Errors
import com.mercadolivro.mercadolivro.api.extension.toBook
import com.mercadolivro.mercadolivro.api.extension.toBookResponse
import com.mercadolivro.mercadolivro.api.extension.toBookResponsePage
import com.mercadolivro.mercadolivro.api.extension.updateWith
import com.mercadolivro.mercadolivro.api.model.request.BookRequest
import com.mercadolivro.mercadolivro.api.model.request.BookUpdateRequest
import com.mercadolivro.mercadolivro.api.model.response.BookResponse
import com.mercadolivro.mercadolivro.domain.exception.BookNotActiveException
import com.mercadolivro.mercadolivro.domain.exception.BookNotFoundException
import com.mercadolivro.mercadolivro.domain.model.Book
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import com.mercadolivro.mercadolivro.domain.repository.BookRepository
import com.mercadolivro.mercadolivro.infra.specification.BookSpecs
import jakarta.transaction.Transactional
import org.springframework.context.annotation.Lazy
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class BookService(
    @Lazy val customerService: CustomerService,
    val bookRepository: BookRepository
) {

    fun getById(id: Long): BookResponse {
        return findById(id).toBookResponse()
    }

    @Transactional
    fun create(book: BookRequest): BookResponse {
        val customer = customerService.findById(book.customerId!!)
        return bookRepository.save(
            book.toBook(customer)
        ).toBookResponse()
    }

    fun findBookByFilter(name: String?, status: BookStatus?, pageable: Pageable): Page<BookResponse> {
        val spec = BookSpecs.filterBy(name, status)
        return bookRepository.findAll(spec, pageable).toBookResponsePage()
    }

    @Transactional
    fun alter(id: Long, book: BookUpdateRequest): BookResponse {
        val currentBook: Book = findById(id)

        currentBook.updateWith(book)

        return currentBook.toBookResponse()
    }

    @Transactional
    fun remove(id: Long) {
        val book = findById(id)
        book.updateStatus(BookStatus.CANCELADO)
    }

    @Transactional
    fun deleteByCustomer(customerId: Long) {
        bookRepository.updateStatusByCustomerId(customerId, BookStatus.DELETADO)
    }

    fun findById(id: Long): Book {
        return bookRepository.findById(id).orElseThrow {
            BookNotFoundException(Errors.ERR1001.message.format(id)) }
    }

    fun findAllByIdsAndStatus(bookIds: Set<Long>, status: BookStatus): List<Book> {
        val books = bookRepository.findAllByIdInAndStatus(bookIds, status).toList()

        if (books.size != bookIds.size) {
            throw BookNotActiveException(Errors.ERR1002.message)
        }

        return books
    }

    fun purchase(books: MutableList<Book>) {
        books.map {
            it.updateStatus(BookStatus.VENDIDO)
        }

        bookRepository.saveAll(books)
    }
}