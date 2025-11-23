package com.ibank.cards_service.controller;

import com.ibank.cards_service.dto.CardsContactInfo;
import com.ibank.cards_service.dto.CardsResponseDto;
import com.ibank.cards_service.dto.ResponseDto;
import com.ibank.cards_service.entity.Cards;
import com.ibank.cards_service.service.ICardsService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cards")
@AllArgsConstructor
@EnableConfigurationProperties(CardsContactInfo.class)
@Validated
@OpenAPIDefinition(
        info = @Info(
                title = "Cards Service",
                version = "1.0",
                description = "Cards Service",
                contact = @Contact(
                        name = "Cards Service",
                        email = "cards-service@ibank.com",
                        url = "https://ibank.com"
                )
        )
)

@Tag(name = "Cards Controller")
public class CardsController {

    private ICardsService cardsService;
    private Environment environment;
    private CardsContactInfo cardsContactInfo;

    @Operation(summary = "Get properties",
            description = "Get properties")
    @ApiResponse(responseCode = "200",
            description = "Properties fetched successfully")
    @ApiResponse(responseCode = "400",
            description = "Properties not fetched successfully")
    @GetMapping("/getproperties")
    public ResponseEntity<ResponseDto> getProperties() {
        return ResponseEntity.
                ok(new ResponseDto(environment.getProperty("server.port"), "200"));
    }

    @Operation(summary = "Create card",
            description = "Create card")
    @ApiResponse(responseCode = "201",
            description = "Card created successfully")
    @ApiResponse(responseCode = "400",
            description = "Card not created successfully")
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCards(@Valid @RequestBody CardsResponseDto cards) {
        System.out.println("Mobile received: '" + cards.getMobileNumber() + "'");
        System.out.println("Length: " + cards.getMobileNumber().length());
        cardsService.createCards(cards.getMobileNumber());
        return ResponseEntity.ok(new ResponseDto("Card created successfully", "201"));
    }

    @Operation(summary = "Get all cards",
            description = "Get all cards")
    @ApiResponse(responseCode = "200",
            description = "Cards fetched successfully")
    @ApiResponse(responseCode = "400",
            description = "Cards not fetched successfully")
    @GetMapping("/getallcards")
    public ResponseEntity<List<CardsResponseDto>> getAllCardsDetails(){
       List<CardsResponseDto> getAllCardsInfo = cardsService.getAllCardsInfo();
       return ResponseEntity
               .status(HttpStatus.OK)
               .body(getAllCardsInfo);
    }

    @Operation(summary = "Get card by mobile number",
            description = "Get card by mobile number")
    @ApiResponse(responseCode = "200",
            description = "Card fetched successfully")
    @ApiResponse(responseCode = "400",
            description = "Card not fetched successfully")
    @GetMapping("/getcardbymobile/{mobileNumber}")
    public ResponseEntity<CardsResponseDto> getCardByMobileNumber(@PathVariable String mobileNumber){
        Optional<CardsResponseDto> card = cardsService.findByMobileNumber(mobileNumber);
        return ResponseEntity.ok(card.get());
    }

    @Operation(summary = "Update card",
            description = "Update card")
    @ApiResponse(responseCode = "200",
            description = "Card updated successfully")
    @ApiResponse(responseCode = "400",
            description = "Card not updated successfully")
    @PutMapping("/updatecard")
    public ResponseEntity<Cards> updateCard(@Valid @RequestBody CardsResponseDto cardsResponseDto){
        Optional<Cards> card = cardsService.updateCards(cardsResponseDto);
        if(card.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(card.get());
    }

    @Operation(summary = "Delete card",
            description = "Delete card")
    @ApiResponse(responseCode = "200",
            description = "Card deleted successfully")
    @ApiResponse(responseCode = "400",
            description = "Card not deleted successfully")

    @DeleteMapping("/deletecard/{mobileNumber}")
    public ResponseEntity<ResponseDto> deleteCard(@PathVariable String mobileNumber){
        cardsService.deleteCards(mobileNumber);
        return ResponseEntity.ok(new ResponseDto("Card deleted successfully", "200"));
    }

    @Operation(summary = "Delete all cards",
            description = "Delete all cards")
    @ApiResponse(responseCode = "200",
            description = "All cards deleted successfully")
    @ApiResponse(responseCode = "400",
            description = "All cards not deleted successfully")

    @DeleteMapping("/deleteallcards")
    public ResponseEntity<ResponseDto> deleteAllCards(){
        cardsService.deleteAllCards();
        return ResponseEntity.ok(new ResponseDto("All cards deleted successfully", "200"));
    }

    @Operation(summary = "Get properties",
            description = "Get properties")
    @ApiResponse(responseCode = "200",
            description = "Properties fetched successfully")
    @ApiResponse(responseCode = "400",
            description = "Properties not fetched successfully")
    @ApiResponse(responseCode = "500",
            description = "Properties not fetched successfully")

    @GetMapping("/contact-info")
    public ResponseEntity<CardsContactInfo> getProperties1() {
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(cardsContactInfo);
    }

}
