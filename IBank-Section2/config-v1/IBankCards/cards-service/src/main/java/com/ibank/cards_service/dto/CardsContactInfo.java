package com.ibank.cards_service.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "cards")
public record CardsContactInfo(String version,
                               Map<String, String> contactDetails,
                               List<String> onCallSupport) {
}
