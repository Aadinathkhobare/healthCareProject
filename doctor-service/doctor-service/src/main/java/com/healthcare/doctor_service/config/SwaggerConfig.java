package com.healthcare.doctor_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    public OpenAPI apiInfo(){
        return new OpenAPI()
                .info(new Info()
                        .title("doctor_service Api documentation.")
                        .description("Rest API Documentation For doctor_service ")
                        .version("1.0.0"));
    }
}
