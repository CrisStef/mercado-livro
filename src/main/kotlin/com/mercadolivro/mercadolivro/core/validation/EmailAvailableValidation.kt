package com.mercadolivro.mercadolivro.core.validation

import com.mercadolivro.mercadolivro.domain.service.CustomerService
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class EmailAvailableValidation(
    private var customerService: CustomerService
): ConstraintValidator<EmailAvailable, String> {
    override fun isValid(value: String?, context: ConstraintValidatorContext?): Boolean {
        return when {
            value.isNullOrEmpty() -> false
            else -> customerService.emailAvailable(value)
        }
    }
}
