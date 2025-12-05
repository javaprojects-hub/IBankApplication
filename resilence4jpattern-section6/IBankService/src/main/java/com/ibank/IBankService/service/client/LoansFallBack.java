package com.ibank.IBankService.service.client;

import com.ibank.IBankService.dto.LoansDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoansFallBack implements LoansFeignClient{
    @Override
    public ResponseEntity<LoansDto> fetchLoansDetails(String mobileNumber) {
        return null;
    }
}
