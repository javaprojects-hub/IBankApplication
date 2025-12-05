package com.ibank.IBankService.mapper;

import com.ibank.IBankService.dto.CustomerDetailsDto;
import com.ibank.IBankService.dto.CustomerDto;
import com.ibank.IBankService.entity.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

public class CustomerMapper {
    public static CustomerDto mapsToCustomerDto(Customer customer){
        if(Objects.isNull(customer)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Customer is null");
        }
        CustomerDto customerDto = new CustomerDto();
        customerDto.setName(customer.getName());
        customerDto.setGender(customer.getGender());
        customerDto.setAge(customer.getAge());
        customerDto.setEmail(customer.getEmail());
        customerDto.setMobileNumber(customer.getMobileNumber());
        return customerDto;
    }
    public static CustomerDetailsDto mapsToCustomerDetailsDto(Customer customer, CustomerDetailsDto customerDetailsDto){
        customerDetailsDto.setCustomerId(customer.getCustomerId());
        customerDetailsDto.setName(customer.getName());
        customerDetailsDto.setGender(customer.getGender());
        customerDetailsDto.setAge(customer.getAge());
        customerDetailsDto.setEmail(customer.getEmail());
        customerDetailsDto.setMobileNumber(customer.getMobileNumber());
        return customerDetailsDto;
    }

    public static void mapsToCustomer(CustomerDto customerDto, Customer customer) {
        if (customerDto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CustomerDto is null");
        }

        if (customerDto.getName() != null) customer.setName(customerDto.getName());
        if (customerDto.getGender() != null) customer.setGender(customerDto.getGender());
        if (customerDto.getAge() != null) customer.setAge(customerDto.getAge());
        if (customerDto.getEmail() != null) customer.setEmail(customerDto.getEmail());
        if (customerDto.getMobileNumber() != null) customer.setMobileNumber(customerDto.getMobileNumber());
    }

}
