package com.ibank.IBankService.controller;

import com.ibank.IBankService.dto.CustomerDetailsDto;
import com.ibank.IBankService.service.ICustomerService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customer")
@OpenAPIDefinition(
        info = @Info(
                title = "Customer Controller",
                version = "1.0",
                description = "Customer Controller"
        )
)
@Tag(name = "Customer Controller", description = "Customer Controller")
@AllArgsConstructor
public class CustomerController {
    private final ICustomerService customerService;
    @Operation(summary = "Get Customer Details",
            description = "Get Customer Details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Customer Details"),
            @ApiResponse(responseCode = "400",
                    description = "Invalid Mobile Number"),
            @ApiResponse(responseCode = "500",
                    description = "Internal Server Error")
    })
    @GetMapping("/getcustomerdetails/{mobileNumber}")
    public ResponseEntity<CustomerDetailsDto> getCustomerDetails(@PathVariable @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number must be 10 digits")String mobileNumber) {
        CustomerDetailsDto customerDetailsDto = customerService.getCustomerDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDetailsDto);
    }
    @GetMapping("/getallcustomerdetails")
    public ResponseEntity<List<CustomerDetailsDto>> getAllCustomerDetails() {
        List<CustomerDetailsDto> customerDetailsDtoList = customerService.getAllCardsDetails();
        return ResponseEntity.status(HttpStatus.OK).body(customerDetailsDtoList);
    }
}
