package com.ibank.IBankService.service;

import com.ibank.IBankService.dto.CardsResponseDto;
import com.ibank.IBankService.dto.CustomerDetailsDto;
import com.ibank.IBankService.dto.ResponseDto;

import java.util.List;

public interface ICustomerService {
    CustomerDetailsDto getCustomerDetails(String mobileNumber);
    List<CustomerDetailsDto> getAllCardsDetails();
    ResponseDto getProperties();
}
