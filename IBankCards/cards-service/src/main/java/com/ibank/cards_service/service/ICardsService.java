package com.ibank.cards_service.service;

import com.ibank.cards_service.dto.CardsResponseDto;
import com.ibank.cards_service.entity.Cards;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

public interface ICardsService {
    void createCards(String mobileNumber);
    List<CardsResponseDto> getAllCardsInfo();
    Optional<CardsResponseDto> findByMobileNumber(String mobileNumber);
    Optional<Cards> updateCards(CardsResponseDto cardsResponseDto);
    void deleteCards(String mobileNumber);
    @Transactional
    void deleteAllCards();
}
