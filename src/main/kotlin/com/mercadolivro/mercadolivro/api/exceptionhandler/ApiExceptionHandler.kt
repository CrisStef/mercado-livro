package com.mercadolivro.mercadolivro.api.exceptionhandler

import com.mercadolivro.mercadolivro.domain.exception.BookNotActiveException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.BindException
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.context.request.WebRequest
import java.time.OffsetDateTime

@ControllerAdvice
class ApiExceptionHandler {
    companion object {
        private const val MSG_ERROR_GENERIC_USER =
            "Ocorreu um erro interno inesperado no sistema. Tente novamente e, se o problema persistir, entre em contato com o administrador."
    }

    private fun problem(
        status: HttpStatus,
        title: String,
        detail: String? = null,
        message: String? = null,
        fields: List<Problem.Field>? = null
    ) = Problem(
        status = status.value(),
        title = title,
        detail = detail,
        message = message,
        timestamp = OffsetDateTime.now(),
        objects = fields
    )

    private fun Problem.toResponseEntity(status: HttpStatus) = ResponseEntity(this, status)

    @ExceptionHandler(MethodArgumentNotValidException::class, BindException::class)
    fun handleValidationExceptions(ex: Exception, request: WebRequest): ResponseEntity<Problem> {
        val bindingResult = when (ex) {
            is MethodArgumentNotValidException -> ex.bindingResult
            is BindException -> ex.bindingResult
            else -> throw IllegalArgumentException("Unsupported exception type")
        }

        val fields = bindingResult.allErrors.map { error ->
            Problem.Field(
                name = (error as? FieldError)?.field ?: error.objectName,
                userMessage = error.defaultMessage ?: "Campo inválido"
            )
        }

        return problem(
            status = HttpStatus.BAD_REQUEST,
            title = "Parâmetro inválido",
            detail = "Um ou mais campos estão inválidos. Corrija e tente novamente.",
            message = MSG_ERROR_GENERIC_USER,
            fields = fields
        ).toResponseEntity(HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(Exception::class)
    fun handleUnexpected(e: Exception, request: WebRequest) =
        problem(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Erro interno",
            MSG_ERROR_GENERIC_USER,
            MSG_ERROR_GENERIC_USER
        )
            .also { e.printStackTrace() }
            .toResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR)

    @ExceptionHandler(BookNotActiveException::class)
    fun handleBookNotActive(e: BookNotActiveException): ResponseEntity<Problem> {
        val problem = Problem(
            status = HttpStatus.BAD_REQUEST.value(),
            title = "Livro indisponível",
            detail = e.message,
            message = "Não foi possível concluir a compra.",
            timestamp = OffsetDateTime.now()
        )
        return ResponseEntity(problem, HttpStatus.BAD_REQUEST)
    }
}