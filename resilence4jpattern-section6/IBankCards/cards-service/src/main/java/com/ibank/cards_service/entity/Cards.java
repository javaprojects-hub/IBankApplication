package com.ibank.cards_service.entity;

import com.ibank.cards_service.constants.CardType;
import com.ibank.cards_service.constants.CardsStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ibank.cards_service.entity.BaseEntity;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Cards extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be a valid 10-digit Indian number")
    private String mobileNumber;

    @NotBlank(message = "Card number is required")
    @Pattern(regexp = "^[0-9]{16}$", message = "Card number must be 16 digits")
    private String cardNumber;

    @NotNull(message = "Card type is required")
    @Enumerated(EnumType.STRING)
    private CardType cardType;

    @NotBlank(message = "CVV is required")
    @Pattern(regexp = "^[0-9]{3}$", message = "CVV must be 3 digits")
    private String cvv;

    @NotNull(message = "Expiry date is required")
    @Future(message = "Expiry date must be a future date")
    private LocalDateTime expiryDate;

    @NotNull(message = "Card status is required")
    @Enumerated(EnumType.STRING)
    private CardsStatus status;

    @Min(value = 1, message = "Total limit must be greater than 0")
    private int totalLimit;

    @Min(value = 0, message = "Amount used cannot be negative")
    private int amountUsed;

    @Min(value = 0, message = "Available amount cannot be negative")
    private int availableAmount;

}
