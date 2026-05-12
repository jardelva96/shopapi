package com.jardelvieira.shopapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do Swagger / OpenAPI.
 *
 * Acesse a interface visual em:
 *   http://localhost:8080/swagger-ui.html
 *
 * E o JSON da especificação em:
 *   http://localhost:8080/api-docs
 *
 * Pelo Swagger UI você consegue testar todos os endpoints
 * sem precisar de Postman/Insomnia.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI shopApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ShopAPI — E-commerce REST API")
                        .description("API de e-commerce didática — Volume 1 do livro " +
                                "\"Java com Spring Boot — Do Zero ao Deploy\"")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Jardel Vieira Alves")
                                .email("jardelmgdata@gmail.com")));
    }
}
