package com.ibank.IBankService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "CustomerDto", description = "CustomerDto")
public class CustomerDto {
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
    @Schema(description = "customer account details")
    private AccountDto accountDto;
}
