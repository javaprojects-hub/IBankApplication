package com.ibank.gatewayserver.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallBackController {

    @RequestMapping("/fallback/accounts")
    public Mono<String> accountsFallback() {
        return Mono.just("Accounts service is down. Please try again later");
    }

    @RequestMapping("/fallback/cards")
    public Mono<String> cardsFallback() {
        return Mono.just("Cards service is down. Please try again later");
    }

    @RequestMapping("/fallback/loans")
    public Mono<String> loansFallback() {
        return Mono.just("Loans service is down. Please try again later");
    }

}
