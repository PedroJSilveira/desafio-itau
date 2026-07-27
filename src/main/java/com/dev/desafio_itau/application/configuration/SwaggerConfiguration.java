package com.dev.desafio_itau.application.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The Class SwaggerConfiguration
 *
 * @author Pedro Junho Silveira
 * @since 27/07/2026
 */

@Configuration
@OpenAPIDefinition
public class SwaggerConfiguration {

    @Bean
    public OpenAPI swaggerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Investments API")
                        .description("Documentation for Itaú Challenge API")
                        .contact(new Contact()
                                .name("Pedro Junho Silveira")
                                .email("pedrojunhocontato@gmail.com"))
                );
    }

}
