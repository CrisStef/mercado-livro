package com.mercadolivro.mercadolivro.domain.exception

class BookStatusChangeNotAllowedException(val ms: String) : BusinessException(ms) {}