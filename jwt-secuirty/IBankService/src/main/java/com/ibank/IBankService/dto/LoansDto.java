package com.ibank.IBankService.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoansDto {
    @NotNull(message ="Mobile must not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number must be 10 digits")
    private String mobileNumber;
    @NotEmpty(message = "Loan number cannot be null or empty")
    @Pattern(regexp = "(^$[0-9]{10})", message = "Loan Number must be 12 digits")
    private String loanNumber;
    @NotEmpty(message = "LoanType can not be a null or empty")
    private String loanType;
    @PositiveOrZero(message = "Total loan amount paid should be equal or greater than zero")
    private int totalLoan;
    private int amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
    private int outstandingAmount;




}
