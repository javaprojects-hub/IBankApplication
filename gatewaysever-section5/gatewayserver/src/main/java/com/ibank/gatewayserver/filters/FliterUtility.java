package com.ibank.gatewayserver.filters;


import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import java.util.List;

@Component
public class FliterUtility {
    public static final String CORELATION_ID = "IBank-correlation-id";

    public String getCorrelationId(HttpHeaders headers){
        if(headers.get(CORELATION_ID) != null){
            List<String> correlationIds = headers.get(CORELATION_ID);
            return correlationIds.stream().findFirst().get();
        }
        return null;
    }
    public ServerWebExchange setCorrelationId(ServerWebExchange exchange, String correlationId){
        exchange.getRequest().mutate().header(CORELATION_ID, correlationId).build();
        return exchange;
    }
}
