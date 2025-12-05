package com.ibank.IBankService.controller;


import com.ibank.IBankService.constant.Constants;
import com.ibank.IBankService.dto.AccountContactInfoDto;
import com.ibank.IBankService.dto.CustomerDto;
import com.ibank.IBankService.dto.ResponseDto;
import com.ibank.IBankService.entity.Customer;
import com.ibank.IBankService.service.IAccounts;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/ibank")
@EnableConfigurationProperties(AccountContactInfoDto.class)
@Validated
@OpenAPIDefinition(
        info = @Info(
                title = "IBank Service",
                version = "1.0",
                contact = @Contact(name = "IBank", email = "ibank@gmail.com", url = "https://ibank.com"),
                description = "IBank Service",
                license = @License(name = "IBank License", url = "https://ibank.com/license")
        )
)
@Schema(description = "AccountsController")
@Tag(name = "Crud apis in AccountsController", description = "AccountsController")
public class AccountsController {

    private final IAccounts iAccounts;
    private final Environment environment;
    private final AccountContactInfoDto accountContactInfoDto;
    private final Logger logger = LoggerFactory.getLogger(AccountsController.class);
    public AccountsController(IAccounts iAccounts, Environment environment, AccountContactInfoDto accountContactInfoDto) {
        this.iAccounts = iAccounts;
        this.environment = environment;
        this.accountContactInfoDto = accountContactInfoDto;
    }

    /*@Value("${build.version}")
    private String buildVersion;*/

    @Operation(summary = "Get Account Info", description = "Get Account Info")
    @GetMapping("/info")
    @Retry(name = "getAccountInfo", fallbackMethod = "getAccountInfoFallback")
    @RateLimiter(name = "getAccountInfo", fallbackMethod = "getAccountInfoFallback")
    public String getAccountInfo(){
        logger.debug("getAccountInfo method is called");

        String portNumber = environment.getProperty("server.port");
        String applicationName = environment.getProperty("spring.application.name");
        return "Welcome to the IBank Services" + applicationName + " "+ " running on port " + " " + portNumber;
    }
    public String getAccountInfoFallback(Exception e){
        return "Welcome to the IBank Services is down and please try after some time";
    }

    @Operation(summary = "Create Account",
            description = "Create Account")
    @ApiResponse(
            responseCode = "201",
            description = "Account created successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid input"
    )
    @ApiResponse(
            responseCode = "500",
            description = "Internal server error"
    )
    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody Customer customer){
        iAccounts.createAccount(customer);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(Constants.STATUS_201, Constants.STATUS_MESSAGE_201));
    }

    @Operation(summary = "Get Customer Details By Customer Id",
            description = "Get Customer Details By Customer Id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details fetched successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value = "/fetchById/{customerId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Optional<CustomerDto>> getCustomerDetailsByCustomerId(@PathVariable Long customerId){
       Optional<CustomerDto> customerDto = iAccounts.getCustomerDetailsByCustomerId(customerId);
       if(customerDto.isEmpty()){
           return ResponseEntity.status(HttpStatus.NOT_FOUND)
                   .body(customerDto);
       }
       return ResponseEntity.status(HttpStatus.OK)
               .body(customerDto);
    }
    @Operation(summary = "fetchByMobileNumber",
            description = "get Details of Customer"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details fetched successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @GetMapping("/fetchByMobileNumber")
    public ResponseEntity<CustomerDto> getAccountDetailsByMobileNumber(@RequestParam String mobileNumber){
        if(Objects.isNull(mobileNumber) || mobileNumber.isEmpty() ){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        CustomerDto customerDto = iAccounts.fetchAccountDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK)
                .body(customerDto);
    }

    @Operation(summary = "fetchAll",
            description = "get Details of Customer"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details fetched successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/fetchAll")
    public ResponseEntity<List<CustomerDto>> getAllCustomers(){
        List<CustomerDto> customerDto = iAccounts.getAllCustomers();
        return ResponseEntity.status(HttpStatus.OK)
                .body(customerDto);
    }
    @Operation(summary = "update",
            description = "update Details of Customer"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @PutMapping(value = "/update", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto> updateAccount(@Valid @RequestBody CustomerDto customerDto){
      boolean isUpdated = iAccounts.updateAccount(customerDto);
       if(isUpdated){
           return ResponseEntity.status(HttpStatus.OK)
                   .body(new ResponseDto(Constants.STATUS_200, Constants.STATUS_MESSAGE_200));
       }
       else{
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                   .body(new ResponseDto("500", Constants.STATUS_MESSAGE_500));
       }
    }

    @Operation(summary = "updateByMobileNumber",
            description = "update Details of Customer by Mobile Number"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @ApiResponse(
            responseCode = "200",
            description = "Customer details updated successfully"
    )

    @PutMapping(value = "/updateByMobileNumber", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto> updateAccountByMobileNumber(@Valid @RequestBody CustomerDto customerDto){
        boolean isUpdated = iAccounts.updateAccountByMobileNumber(customerDto);
        if(isUpdated){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(Constants.STATUS_200, Constants.STATUS_MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("500", Constants.STATUS_MESSAGE_500));
        }
    }

    @Operation(summary = "delete",
            description = "delete Details of Customer by Customer Id"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Customer details deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @ApiResponse(
            responseCode = "200",
            description = "Customer details deleted successfully"
    )

    @DeleteMapping(value = "/delete/{customerId}")
    public ResponseEntity<ResponseDto> deleteAccount(@PathVariable Long customerId){
        boolean isDeleted = iAccounts.deleteAccount(customerId);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(Constants.STATUS_200, Constants.STATUS_MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("500", Constants.STATUS_MESSAGE_500));
        }
    }

    @Operation(summary = "convertJsonToPojoObjects",
            description = "convert Json to Pojo Objects"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Json to Pojo Objects converted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @ApiResponse(
            responseCode = "200",
            description = "Json to Pojo Objects converted successfully"
    )

   @GetMapping(value = "/convertJsonToPojoObjects", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto> convertJsonToPojoObjects(@RequestHeader String value){
        iAccounts.convertJsonToPojoObjects(value);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto(Constants.STATUS_200, Constants.STATUS_MESSAGE_200));
    }

    @Operation(summary = "getAccountContactInfo",
            description = "getAccountContactInfo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Account contact info fetched successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @ApiResponse(
            responseCode = "200",
            description = "Account contact info fetched successfully"
    )
    @GetMapping(value = "contact-info",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AccountContactInfoDto> getAccountContactInfo(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(accountContactInfoDto);
    }


}
