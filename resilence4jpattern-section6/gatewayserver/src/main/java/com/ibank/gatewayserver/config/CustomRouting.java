package com.ibank.gatewayserver.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDate;

@Configuration
public class CustomRouting {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("accounts-service", r -> r.path("/ibank/accounts/**")
                        .filters(f -> f
                                .rewritePath("/ibank/accounts/(?<segment>.*)", "/${segment}")
                                .addResponseHeader("X-accounts-Service", LocalDate.now().toString())
                                .circuitBreaker(config -> config
                                        .setName("accounts-circuit-breaker")
                                        .setFallbackUri("forward:/fallback/accounts"))
                                .retry(config -> config.setRetries(3).setMethods(HttpMethod.GET)
                                        .setBackoff(Duration.ofMillis(1000), Duration.ofSeconds(2),2,true))
                                .requestRateLimiter(config-> config.setRateLimiter(redisRateLimiter()).setKeyResolver(userKeyResolver()))
                        )
                        .uri("lb://accounts-service"))
                .route("cards-service", r -> r.path("/ibank/cards/**")
                        .filters(f -> f
                                .rewritePath("/ibank/cards/(?<segment>.*)", "/${segment}")
                                .addResponseHeader("X-Card-Service", LocalDate.now().toString())
                                .circuitBreaker(config -> config
                                        .setName("cards-circuit-breaker")
                                        .setFallbackUri("forward:/fallback/cards"))
                                .retry(config -> config.setRetries(3).setMethods(HttpMethod.GET)
                                        .setBackoff(Duration.ofMillis(1000), Duration.ofSeconds(2),2,true))
                                .requestRateLimiter(config-> config.setRateLimiter(redisRateLimiter()).setKeyResolver(userKeyResolver()))
                        )
                        .uri("lb://cards-service"))

                .route("loans-service", r -> r.path("/ibank/loans/**")
                        .filters(f -> f
                                .rewritePath("/ibank/loans/(?<segment>.*)", "/${segment}")
                                .addResponseHeader("X-Loans-Service", LocalDate.now().toString())
                                .circuitBreaker(config -> config
                                        .setName("loans-circuit-breaker")
                                        .setFallbackUri("forward:/fallback/loans"))
                                .retry(config -> config.setRetries(3).setMethods(HttpMethod.GET)
                                        .setBackoff(Duration.ofMillis(1000), Duration.ofSeconds(2),2,true))
                                .requestRateLimiter(config->config.setRateLimiter(redisRateLimiter()).setKeyResolver(userKeyResolver()))
                        )
                        .uri("lb://loans-service"))

            .build();
    }

    @Bean
    public Customizer<ReactiveResilience4JCircuitBreakerFactory> defaultCustomizer(){
        return factory -> factory.configureDefault(
                id-> new Resilience4JConfigBuilder(id)
                        .circuitBreakerConfig(CircuitBreakerConfig.ofDefaults())
                        .timeLimiterConfig(TimeLimiterConfig.custom().timeoutDuration(Duration.ofSeconds(5)).build())
                        .build()
        );
    }

    @Bean
    public RedisRateLimiter redisRateLimiter(){
        return new RedisRateLimiter(1,1,1);
    }

    @Bean
    public KeyResolver userKeyResolver(){
        return exchange -> Mono.justOrEmpty(exchange.getRequest().getQueryParams().getFirst("user"))
                .defaultIfEmpty("defaultUser");
    }

}
