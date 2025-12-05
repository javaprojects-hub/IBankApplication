package com.ibank.gatewayserver.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class CustomRouting {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("accounts-service", r -> r.path("/ibank/accounts/**")
                    .filters(f->f.rewritePath("/ibank/accounts/(.*)", "/$1")
                            .addResponseHeader("X-accounts-Service", LocalDate.now().toString()))
                 .uri("lb://accounts-service"))

                .route("cards-service", r -> r.path("/ibank/cards/**")
                .filters(f->f.rewritePath("/ibank/cards/(.*)", "/$1")
                        .addResponseHeader("X-Card-Service", LocalDate.now().toString()))
                .uri("lb://cards-service"))

                .route("loans-service", r -> r.path("/ibank/loans/**")
                .filters(f->f.rewritePath("/ibank/loans/(.*)", "/$1")
                        .addResponseHeader("X-Loans-Service", LocalDate.now().toString()))
                .uri("lb://loans-service"))

            .build();
    }
}
