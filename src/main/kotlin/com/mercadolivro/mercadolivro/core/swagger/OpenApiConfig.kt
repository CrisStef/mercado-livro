package com.mercadolivro.mercadolivro.core.swagger

import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.OpenAPI
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {
    @Bean
    fun customOpenAPI() = OpenAPI()
        .info(
            Info()
                .title("MercadoLivro API")
                .version("v1")
                .description("Documentação da API do MercadoLivro")
        )
}