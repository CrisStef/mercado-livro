package com.mercadolivro.mercadolivro.domain.repository

import com.mercadolivro.mercadolivro.domain.model.Book
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param

interface BookRepository : CrudRepository<Book, Long>, JpaSpecificationExecutor<Book> {
    fun findByCustomerId(customerId: Long): List<Book>

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(
        """
        UPDATE Book b 
        SET b.status = :status 
        WHERE b.customer.id = :customerId 
          AND b.status NOT IN (
              com.mercadolivro.mercadolivro.domain.model.enums.BookStatus.CANCELADO, 
              com.mercadolivro.mercadolivro.domain.model.enums.BookStatus.DELETADO
          )
        """
    )
    fun updateStatusByCustomerId(
        @Param("customerId") customerId: Long,
        @Param("status") status: BookStatus
    ): Int

    fun findAllByIdInAndStatus(bookIds: Set<Long>, status: BookStatus): List<Book>
}