package com.ibank.IBankService.service.client;

import com.ibank.IBankService.dto.CardsResponseDto;
import com.ibank.IBankService.dto.ResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "cards-service", fallback = CardsFallBack.class)
public interface CardsFeignClient {

    @GetMapping(value = "/cards/getcardbymobile/{mobileNumber}", consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CardsResponseDto> getCardByMobileNumber(@PathVariable String mobileNumber);
    @GetMapping("/getallcards")
    public ResponseEntity<List<CardsResponseDto>> getAllCardsDetails();
    @GetMapping("/getproperties")
     ResponseEntity<ResponseDto> getProperties();

}
