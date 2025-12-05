package com.ibank.gatewayserver.filters;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import org.slf4j.Logger;

@Order(1)
@Component
public class RequestTraceFliter implements GlobalFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestTraceFliter.class);

    @Autowired
    FliterUtility filterUtility;
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders headers = exchange.getRequest().getHeaders();
        if(isCorrelationIdPresent(headers)){
            logger.debug("{} correlation id found in the request header");
            filterUtility.getCorrelationId(headers);
        }
        else{
            String corelationId = generateCorrelationId();
           exchange = filterUtility.setCorrelationId(exchange, corelationId);
           logger.debug("{} correlation id generated in the request header", corelationId);
        }

        return chain.filter(exchange);
    }
    private boolean isCorrelationIdPresent(HttpHeaders headers){
        if(filterUtility.getCorrelationId(headers) != null){
            return true;
        }
        return false;
    }
    private String generateCorrelationId(){
        return java.util.UUID.randomUUID().toString();
    }
}
