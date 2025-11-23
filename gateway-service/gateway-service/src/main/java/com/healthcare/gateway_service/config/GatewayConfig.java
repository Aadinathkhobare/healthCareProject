package com.healthcare.gateway_service.config;

import com.healthcare.gateway_service.filter.JwtAuthFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public GatewayConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // ✅ Auth + User Management
                .route("user-service", r -> r.path("/api/**")
                        .filters(f -> f.filter(jwtAuthFilter.apply(new JwtAuthFilter.Config())))
                        .uri("lb://USER-SERVICE"))

                // ✅ Doctor Service
                .route("doctor-service", r -> r.path("/doctor-service/**")
                        .filters(f -> f.filter(jwtAuthFilter.apply(new JwtAuthFilter.Config())))
                        .uri("lb://DOCTOR-SERVICE"))

                // ✅ Patient Service
                .route("patient-service", r -> r.path("/patient-service/**")
                        .filters(f -> f.filter(jwtAuthFilter.apply(new JwtAuthFilter.Config())))
                        .uri("lb://PATIENT-SERVICE"))

                // ✅ Billing Service
                .route("billing-service", r -> r.path("/billing-service/**")
                        .filters(f -> f.filter(jwtAuthFilter.apply(new JwtAuthFilter.Config())))
                        .uri("lb://BILLING-SERVICE"))

                .build();
    }
}
