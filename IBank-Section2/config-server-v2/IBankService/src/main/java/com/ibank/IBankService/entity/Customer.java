package com.ibank.IBankService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name should be between 2 and 50 characters")
    private String name;
    @NotBlank(message = "gender is required")
    @Pattern(regexp = "^(male|female)$", message = "Gender should be male or female")
    private String gender;
    @NotBlank(message = "age is required")
    @Min(value = 18, message = "Age should be at least 18")
    @Max(value = 60, message = "Age should be at most 60")
    private String age;
    @Email(message = "Email is required")
    private String email;
    @NotBlank(message = "Mobile Number is required")
    @Pattern(regexp = "^\\d{10}$", message = "Mobile Number should be 10 digits")
    private String mobileNumber;

}
