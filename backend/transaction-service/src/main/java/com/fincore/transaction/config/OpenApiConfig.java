package com.fincore.transaction.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI transactionServiceAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("FinCore Nexus - Transaction Service API")
                        .description("Milestone 1 - Transaction Service APIs")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Vanisree")
                                .email("vanisree@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }
}