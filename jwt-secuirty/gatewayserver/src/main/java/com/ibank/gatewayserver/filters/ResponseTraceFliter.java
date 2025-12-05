package com.ibank.gatewayserver.filters;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration
public class ResponseTraceFliter {
    private static final Logger logger = LoggerFactory.getLogger(ResponseTraceFliter.class);

    @Autowired
    FliterUtility filterUtility;
    @Bean
    public GlobalFilter postGlobalFilter(){
        return (exchange, chain)->{
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                HttpHeaders headers = exchange.getResponse().getHeaders();
                String correlationId = filterUtility.getCorrelationId(headers);
                logger.debug("{} correlation id generated in the response header", correlationId);
              exchange.getResponse().getHeaders().add(filterUtility.CORELATION_ID, correlationId);

            }));
        };
    }

}
