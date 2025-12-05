package com.ibank.IBankService.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Account extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    @Size(min = 12, max = 12, message = "Account number must be 12 digits")
    @Column(unique = true, nullable = false)
    private String accountNumber;
    @NotBlank(message = "Account Type is required")
    private String accountType;
    @NotBlank(message = "Branch Address is required")
    private String branchAddress;
}
