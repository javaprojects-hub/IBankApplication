package com.ibank.cards_service.dto;

import com.ibank.cards_service.constants.CardType;
import com.ibank.cards_service.constants.CardsStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardsResponseDto {
    private Long cardId;
    private String mobileNumber;
    private String cardNumber;
    private CardType cardType;
    private String cvv;
    private LocalDateTime expiryDate;
    private CardsStatus status;
    private int totalLimit;
    private int amountUsed;
    private int availableAmount;
}
