package com.healthcare.billing_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    public OpenAPI apiInfo(){
        return new OpenAPI()
                .info(new Info()
                        .title("billing_service Api Documentation")
                        .description("REST API documentation for billing_service ")
                        .version("1.0.0"));
    }
}
