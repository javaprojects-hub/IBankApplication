package com.ibank.IBankService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema( name ="customerDetailsDto",
        description = "Customer Details of accounts, cards, and loans"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDetailsDto {
    @Schema(description = "Customer Id")
    private Long customerId;
    @Schema(description = "Customer Name")
    private String name;
    @Schema(description = "customer gender")
    private String gender;
    @Schema(description = "customer age")
    private String age;
    @Schema(description = "customer email")
    private String email;
    @Schema(description = "customer mobile number")
    private String mobileNumber;
    @Schema( description = "customer account details")
    private AccountDto accountDto;
    @Schema( description = "customer cards details")
    private CardsResponseDto cardsResponseDto;
    @Schema( description = "customer loans details")
    private LoansDto loansDto;
}
