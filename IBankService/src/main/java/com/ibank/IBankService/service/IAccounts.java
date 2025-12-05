package com.ibank.IBankService.service;


import com.ibank.IBankService.dto.CustomerDto;
import com.ibank.IBankService.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface IAccounts {
    void createAccount(Customer customer);
    Optional<CustomerDto> getCustomerDetailsByCustomerId(Long customerId);
    CustomerDto fetchAccountDetails(String mobileNumber);
    boolean updateAccount(CustomerDto customerDto);
    boolean updateAccountByMobileNumber(CustomerDto customerDto);
    List<CustomerDto> getAllCustomers();
    boolean deleteAccount(Long customerId);
    void convertJsonToPojoObjects(String value);
}
