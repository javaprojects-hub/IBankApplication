package com.ibank.IBankService.service.client;

import com.ibank.IBankService.dto.CardsResponseDto;
import com.ibank.IBankService.dto.ResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class CardsFallBack implements CardsFeignClient{
    @Override
    public ResponseEntity<CardsResponseDto> getCardByMobileNumber(String mobileNumber) {

        return null;
    }

    @Override
    public ResponseEntity<List<CardsResponseDto>> getAllCardsDetails() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseDto> getProperties() {
        return null;
    }
}
