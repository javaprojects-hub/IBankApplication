package com.ibank.cards_service.service.impl;

import com.ibank.cards_service.constants.CardType;
import com.ibank.cards_service.constants.CardsStatus;
import com.ibank.cards_service.dto.CardsResponseDto;
import com.ibank.cards_service.entity.Cards;
import com.ibank.cards_service.exception.CardAlreadyExisted;
import com.ibank.cards_service.mapper.CardsMapper;
import com.ibank.cards_service.repository.CardsRepository;
import com.ibank.cards_service.service.ICardsService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class CardsServiceImpl implements ICardsService {
    private final CardsRepository cardsRepository;
    @Override
    public void createCards(String mobileNumber) {
        mobileNumber = mobileNumber.trim();
        if(!mobileNumber.matches("^[6-9]\\d{9}$")){
            throw new IllegalArgumentException("Mobile number must be 10 digits");
        }
      Optional<Cards> optionalCards= cardsRepository.findByMobileNumber(mobileNumber);
      if(optionalCards.isPresent()){
        throw new CardAlreadyExisted("Card","mobileNumber",mobileNumber);
      }
      cardsRepository.save(createNewCard(mobileNumber));
    }

    @Override
    public List<CardsResponseDto> getAllCardsInfo() {
        List<Cards> cardsList = cardsRepository.findAll();
        return cardsList.stream()
               .map(CardsMapper::mapToCardsResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CardsResponseDto> findByMobileNumber(String mobileNumber) {
        Optional<Cards> optionalCards = cardsRepository.findByMobileNumber(mobileNumber);
        if(optionalCards.isPresent()){
            return Optional.of(CardsMapper.mapToCardsResponseDto(optionalCards.get()));
        }
        return Optional.empty();
       /* return optionalCards.map(CardsMapper::mapToCardsResponseDto);*/
    }

    @Override
    public Optional<Cards> updateCards(CardsResponseDto cardsResponseDto) {
       Cards cards = cardsRepository.findByMobileNumber(cardsResponseDto.getMobileNumber()).orElseThrow(
               () -> new CardAlreadyExisted("Card","mobileNumber",cardsResponseDto.getMobileNumber()));
       CardsMapper.mapsToCards(cardsResponseDto, cards);
       Cards savedCards = cardsRepository.save(cards);
       return Optional.of(savedCards);
    }

    @Override
    public void deleteCards(String mobileNumber) {

       if(!mobileNumber.isEmpty()){
           cardsRepository.deleteByMobileNumber(mobileNumber);
       }
       else{
           throw new IllegalArgumentException("Mobile number is required");
       }
    }

    @Override
    @Transactional
    public void deleteAllCards() {
        if(cardsRepository.findAll().isEmpty()){
            throw new IllegalArgumentException("No cards found");
        }
        cardsRepository.deleteAll();
    }

    private Cards createNewCard(String mobileNumber){
        Cards cards = new Cards();
        cards.setMobileNumber(mobileNumber);
        cards.setCardNumber(generateCardNumber());
        cards.setCardType(CardType.DEBIT);
        cards.setCvv(generateRandomCvv());
        cards.setExpiryDate(LocalDateTime.now().plusYears(5));
        cards.setStatus(CardsStatus.ACTIVE);
        cards.setTotalLimit(10000);
        cards.setAmountUsed(0);
        cards.setAvailableAmount(10000);
        return cards;
    }

    private String generateCardNumber(){
        String cardNumber = "3648221";
        int totalLength = 16;
        int remainingLength = totalLength - cardNumber.length();
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(cardNumber);
        for(int i = 0; i < remainingLength; i++){
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
    private String generateRandomCvv(){
        SecureRandom random = new SecureRandom();
      int cvv = random.nextInt(99)+100;
        return String.valueOf(cvv);
    }

    private void sendOtp(String mobileNumber){
       if(mobileNumber.isEmpty()){
           throw new IllegalArgumentException("Mobile number is required");
       }
      else if(mobileNumber.length() != 10){
           throw new IllegalArgumentException("Mobile number must be 10 digits");
       }
       else if(!mobileNumber.matches("^[6-9]\\d{9}$")){
           throw new IllegalArgumentException("Mobile number must start with 6,7,8,9");
       }
       else{
           Random random = new Random();
           int otp = random.nextInt(900000) + 100000;
           String message = "Your OTP is " + otp;
           System.out.println(message);
       }


    }


}
