package com.ibank.IBankService.service.impl;

import com.ibank.IBankService.dto.CardsResponseDto;
import com.ibank.IBankService.dto.CustomerDetailsDto;
import com.ibank.IBankService.dto.LoansDto;
import com.ibank.IBankService.dto.ResponseDto;
import com.ibank.IBankService.entity.Account;
import com.ibank.IBankService.entity.Customer;
import com.ibank.IBankService.exception.ResourceNotFoundException;
import com.ibank.IBankService.mapper.AccountsMapper;
import com.ibank.IBankService.mapper.CustomerMapper;
import com.ibank.IBankService.repository.AccountsRepository;
import com.ibank.IBankService.repository.CustomerRepository;
import com.ibank.IBankService.service.ICustomerService;
import com.ibank.IBankService.service.client.CardsFeignClient;
import com.ibank.IBankService.service.client.LoansFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ICustomerServiceImpl implements ICustomerService {
    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;
    private final CardsFeignClient cardsFeignClient;
   private final LoansFeignClient loansFeignClient;


    @Override
    public CustomerDetailsDto getCustomerDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
                );
      Account accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", String.valueOf(customer.getCustomerId()))
        );

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapsToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountDto(AccountsMapper.mapsToAccountDto(accounts));
        org.springframework.http.ResponseEntity<CardsResponseDto> cardsResponse = cardsFeignClient.getCardByMobileNumber(mobileNumber);
        if(cardsResponse.getBody() != null){
            customerDetailsDto.setCardsResponseDto(cardsResponse.getBody());
        }

       ResponseEntity<LoansDto> loansResponse = loansFeignClient.fetchLoansDetails(mobileNumber);
        if(loansResponse.getBody() != null){
            customerDetailsDto.setLoansDto(loansResponse.getBody());
        }

        return customerDetailsDto;
    }

    /*
    *  getAllCardsDetails using stream api and also feign client
    * */
    @Override
    public List<CustomerDetailsDto> getAllCardsDetails() {
        List<Customer> customersList = customerRepository.findAll();
        return customersList.stream().
                map(e-> getCustomerDetails(e.getMobileNumber()))
                .collect(Collectors.toList());

         /*List<CustomerDetailsDto> customerDetailsDtos = new ArrayList<>();
         for(Customer customer: customersList){
             CustomerDetailsDto customerDetailsDto = getCustomerDetails(customer.getMobileNumber());
             customerDetailsDtos.add(customerDetailsDto);

         }
        return customerDetailsDtos;*/

        /*
        * List<Customer> customersList = customerRepository.findAll();
        return customersList.stream().map(customer->{
        *  CustomerDetailsDto customerDetailsDto = CustomerMapper.mapsToCustomerDetailsDto(customer, new CustomerDetailsDto());
        *  Account accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
        *    () -> new ResourceNotFoundException("Account", "customerId", String.valueOf(customer.getCustomerId()))
        * );
        * customerDetailsDto.setAccountDto(AccountsMapper.mapsToAccountDto(accounts));
        * org.springframework.http.ResponseEntity<CardsResponseDto> cardsResponse = cardsFeignClient.getCardByMobileNumber(customer.getMobileNumber());
        * customerDetailsDto.setCardsResponseDto(cardsResponse.getBody());
        * ResponseEntity<LoansDto> loansResponse = loansFiegnClient.fetchLoansDetails(customer.getMobileNumber());
        * customerDetailsDto.setLoansDto(loansResponse.getBody());
        * return customerDetailsDto;
        * });
        * */
    }


    @Override
    public ResponseDto getProperties() {

        return null;
    }


}
