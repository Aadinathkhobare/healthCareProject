package com.healthcare.patient_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    public OpenAPI ApiInfo(){
        return new OpenAPI()
                .info(new Info()
                        .title("patient_service API documentation")
                        .description("Rest API For Documentation For patient_service Service")
                        .version("1.0.0"));
    }
}
