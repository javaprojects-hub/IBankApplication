package com.ibank.IBankService.dto;

import com.ibank.IBankService.constant.CardType;
import com.ibank.IBankService.constant.CardsStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class CardsResponseDto {
    private Long cardId;
    @NotNull(message = "Mobile Number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number must be 10 digits")
    private String mobileNumber;
    @NotNull(message = "Card Number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Card Number must be 12 digits")
    private String cardNumber;
    @NotNull(message = "Card Type can not be null or empty")
    private CardType cardType;
    @NotNull(message = "CVV can not be null or empty")
    private String cvv;
    private LocalDateTime expiryDate;
    private CardsStatus status;
    private int totalLimit;
    private int amountUsed;
    private int availableAmount;
}
