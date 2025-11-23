package com.ibank.cards_service.mapper;

import com.ibank.cards_service.dto.CardsResponseDto;
import com.ibank.cards_service.entity.Cards;

public class CardsMapper {
    public static CardsResponseDto mapToCardsResponseDto(Cards cards) {
        CardsResponseDto cardsResponseDto = new CardsResponseDto();
        cardsResponseDto.setCardId(cards.getCardId());
        cardsResponseDto.setMobileNumber(cards.getMobileNumber());
        cardsResponseDto.setCardNumber(cards.getCardNumber());
        cardsResponseDto.setCardType(cards.getCardType());
        cardsResponseDto.setCvv(cards.getCvv());
        cardsResponseDto.setExpiryDate(cards.getExpiryDate());
        cardsResponseDto.setStatus(cards.getStatus());
        cardsResponseDto.setTotalLimit(cards.getTotalLimit());
        cardsResponseDto.setAmountUsed(cards.getAmountUsed());
        cardsResponseDto.setAvailableAmount(cards.getAvailableAmount());
        return  cardsResponseDto;
    }

    public static Cards mapsToCards(CardsResponseDto cardsResponseDto, Cards cards){
        cards.setCardId(cardsResponseDto.getCardId());
        cards.setMobileNumber(cardsResponseDto.getMobileNumber());
        cards.setCardNumber(cardsResponseDto.getCardNumber());
        cards.setCardType(cardsResponseDto.getCardType());
        cards.setCvv(cardsResponseDto.getCvv());
        cards.setExpiryDate(cardsResponseDto.getExpiryDate());
        cards.setStatus(cardsResponseDto.getStatus());
        cards.setTotalLimit(cardsResponseDto.getTotalLimit());
        cards.setAmountUsed(cardsResponseDto.getAmountUsed());
        cards.setAvailableAmount(cardsResponseDto.getAvailableAmount());
        return cards;
    }


}
