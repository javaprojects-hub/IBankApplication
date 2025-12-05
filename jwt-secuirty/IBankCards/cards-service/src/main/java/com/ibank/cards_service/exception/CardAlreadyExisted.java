package com.ibank.cards_service.exception;

public class CardAlreadyExisted extends RuntimeException{
    public CardAlreadyExisted(String resourceName,String fieldName, String fieldValue ) {
        super(String.format("%s already exists with %s : %s",resourceName,fieldName,fieldValue));
    }

}
