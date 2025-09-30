package com.mercadolivro.mercadolivro.domain.model

import com.mercadolivro.mercadolivro.domain.exception.BookStatusChangeNotAllowedException
import com.mercadolivro.mercadolivro.domain.model.enums.BookStatus
import jakarta.persistence.*
import java.math.BigDecimal

@Entity
data class Book(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column
    var name: String,

    @Column
    var price: BigDecimal,

    @ManyToOne
    @JoinColumn(name = "customer_id")
    var customer: Customer? = null,
) {
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: BookStatus = BookStatus.ATIVO
        private set

    fun updateStatus(newStatus: BookStatus) {
        if (status == BookStatus.CANCELADO || status == BookStatus.DELETADO) {
            throw BookStatusChangeNotAllowedException(status.name)
        }
        status = newStatus
    }
}