package com.example.eventos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI eventosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API - Sistema de Eventos")
                        .description("API REST para controle de eventos, locais e participantes. "
                                + "Desenvolvida com Spring Boot, Spring Data JPA e MySQL "
                                + "(Trabalho de POO - Avaliação JPA + REST).")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Trabalho de POO")
                                .email("contato@exemplo.com")));
    }
}
