package com.ibank.IBankService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "AccountDto", description = "AccountDto")
public class AccountDto {
    @Schema(description = "customer-id")
    private Long customerId;
    @Schema(description = "account-number")
    private String accountNumber;
    @Schema(description = "account-type")
    private String accountType;
    @Schema(description = "branch-address")
    private String branchAddress;
}
