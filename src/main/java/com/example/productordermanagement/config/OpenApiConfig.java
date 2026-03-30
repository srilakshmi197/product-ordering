package com.example.productordermanagement.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productOrderOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Product & Order Management System API")
                        .description("REST APIs for customer, product, and order management using Spring Boot and MongoDB.")
                        .version("1.0.0")
                        .contact(new Contact().name("Backend Team").email("backend@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Repository")
                        .url("https://github.com/your-username/product-order-management-system"));
    }
}
