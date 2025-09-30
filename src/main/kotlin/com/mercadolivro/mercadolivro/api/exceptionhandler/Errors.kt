package com.mercadolivro.mercadolivro.api.exceptionhandler

enum class Errors(val message: String) {
    ERR1001("Livro com id = [%s] não encontrado"),
    ERR1002("Alguns livros não estão ativos ou não existem."),
    ERR1101("Customer com id = [%s] não encontrado")
}