package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI VirundhuOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Virundhu API")
                        .description("Comprehensive API documentation for Virundhu - Premium Dining Management System")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Virundhu Support")
                                .email("support@Virundhu.com")));
    }
}
