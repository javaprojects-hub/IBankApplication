package com.ibank.IBankService.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibank.IBankService.constant.Constants;
import com.ibank.IBankService.dto.AccountDto;
import com.ibank.IBankService.dto.CustomerDto;
import com.ibank.IBankService.entity.Account;
import com.ibank.IBankService.entity.Customer;
import com.ibank.IBankService.exception.CustomerAlreadyExistException;
import com.ibank.IBankService.exception.ResourceNotFoundException;
import com.ibank.IBankService.mapper.AccountsMapper;
import com.ibank.IBankService.mapper.CustomerMapper;
import com.ibank.IBankService.repository.AccountsRepository;
import com.ibank.IBankService.repository.CustomerRepository;
import com.ibank.IBankService.service.IAccounts;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
@Data
public class AccountServiceImpl implements IAccounts {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(Customer customer) {
      com.ibank.IBankService.dto.CustomerDto customerDto = CustomerMapper.mapsToCustomerDto(customer);
        Optional<Customer> mobileAlreadyExisted = customerRepository.findByMobileNumber(customer.getMobileNumber());
        if(mobileAlreadyExisted.isPresent()){
            throw new CustomerAlreadyExistException("Customer already exists with mobile number: " + customer.getMobileNumber());
        }
       /* if(customerRepository.findByMobileNumber(customer.getMobileNumber()).isPresent())
        {
            throw new CustomerAlreadyExistException("Customer already exists with mobile number: " + customer.getMobileNumber());
        }*/
        Customer savedCustomer = customerRepository.save(customer);
       Account account =createAccountNumber(savedCustomer);
       Account savedAccount = accountsRepository.save(account);
    }

    private Account createAccountNumber(Customer customer){
        Account newAccount = new Account();
        newAccount.setCustomerId(customer.getCustomerId());
        String prefix = "364822";
        int totalLength = 12;
        int remainingLength = totalLength-prefix.length();
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(prefix);
        for(int i=0; i<remainingLength; i++){
            sb.append(random.nextInt(10));
        }
        /*long randomNumber = 1000000000L + new Random().nextInt(900000000);*/
      long randomNumber  = Long.parseLong(sb.toString());
       newAccount.setAccountNumber(String.valueOf(randomNumber));
        newAccount.setAccountType(Constants.SAVINGS);
        newAccount.setBranchAddress(Constants.BRANCH_ADDRESS);
        return newAccount;
    }

    @Override
    public Optional<CustomerDto> getCustomerDetailsByCustomerId(Long customerId){
        Optional<Customer> optionalCustomer= customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            return Optional.empty();
        }
        return Optional.of(CustomerMapper.mapsToCustomerDto(optionalCustomer.get()));
    }

    @Override
    public CustomerDto fetchAccountDetails(String mobileNumber) {
    Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
            ()->new ResourceNotFoundException("customer", "mobileNumber", mobileNumber)
    );
    Optional<Account> account = accountsRepository.findByCustomerId(customer.getCustomerId());
      if(account.isEmpty()){
          throw new ResourceNotFoundException("account", "customerId", String.valueOf(customer.getCustomerId()));
      }
       com.ibank.IBankService.dto.CustomerDto customerDto = CustomerMapper.mapsToCustomerDto(customer);
       customerDto.setAccountDto(AccountsMapper.mapsToAccountDto(account.get()));
        return customerDto;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isValid = false;
       AccountDto accountDto = customerDto.getAccountDto();
       if(Objects.nonNull(accountDto)){
         Account accounts = accountsRepository.findById(accountDto.getCustomerId()).orElseThrow(
                   ()->new ResourceNotFoundException("account", "AccountNumber", accountDto.getAccountNumber().toString())
           );
           AccountsMapper.mapsToAccount(accountDto, accounts);
         accounts = accountsRepository.save(accounts);
         Long customerId = accounts.getCustomerId();
         Customer customer = customerRepository.findById(customerId).orElseThrow(
                 ()->new ResourceNotFoundException("customer", "customerId", String.valueOf(customerId))
         );
         CustomerMapper.mapsToCustomer(customerDto, customer);
         customerRepository.save(customer);
           isValid = true;
       }
       return isValid;
    }

    @Override
    public boolean updateAccountByMobileNumber(CustomerDto customerDto) {
        String mobileNumber = customerDto.getMobileNumber();
       if(mobileNumber==null || mobileNumber.isEmpty()){
           throw new IllegalArgumentException("Mobile number is required");
       }
      Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
               () -> new ResourceNotFoundException("customer", "mobileNumber", mobileNumber)
       );
       CustomerMapper.mapsToCustomer(customerDto, customer);
       customerRepository.save(customer);
       return true;
    }

    @Override
    public List<CustomerDto> getAllCustomers(){
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(CustomerMapper::mapsToCustomerDto).collect(Collectors.toList());
    }

    @Override
    public boolean deleteAccount(Long customerId) {
        boolean isValid = false;
        Optional<Customer> customer1 = customerRepository.findById(customerId);
        if(customer1.isEmpty()){
            throw new ResourceNotFoundException("customer", "customerId", String.valueOf(customerId));
        }
        Customer customer = customerRepository.findById(customerId).orElseThrow(
                () -> new ResourceNotFoundException("customer", "customerId", String.valueOf(customerId))
        );
        customerRepository.delete(customer);
        isValid = true;
        return isValid;
    }

    @Override
    public void convertJsonToPojoObjects(String value) {
        ObjectMapper objectMapper = new ObjectMapper();
       if(value!=null && !value.isEmpty())
        try {
            CustomerDto customerDto = objectMapper.readValue(value, CustomerDto.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JSON");
        }
    }


}
