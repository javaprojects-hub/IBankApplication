package com.ibank.IBankService.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "accounts")
public record AccountContactInfoDto(String message,
                                    String version,
                                    String contact,
                                    String license,
                                    Map<String, String> contactDetails,
                                    Map<String, String> onCallSupport
                                    ) {

}
