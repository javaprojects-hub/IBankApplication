package com.ibank.cards_service.exception;

import com.ibank.cards_service.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalException {
    @ExceptionHandler(CardAlreadyExisted.class)
    public ResponseEntity<ErrorResponseDto> handleCardAlreadyExistedException(CardAlreadyExisted ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }

    public ResponseEntity<ErrorResponseDto> handleMethodArgumentValidException(MethodArgumentNotValidException ex){
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }
    @ExceptionHandler(HttpClientErrorException.MethodNotAllowed.class)
    public ResponseEntity<ErrorResponseDto> handleMethodNotAllowed(HttpClientErrorException.MethodNotAllowed methodNotAllowed, WebRequest webRequest){

        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(methodNotAllowed.getMessage());
        errorResponseDto.setStatus("405");
        errorResponseDto.setPath(webRequest.getDescription(false));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }
    @ExceptionHandler(HttpClientErrorException.BadRequest.class)
    public ResponseEntity<ErrorResponseDto> handleMethodNotAllowed(HttpClientErrorException.BadRequest badRequest, WebRequest webRequest){
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(badRequest.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath(webRequest.getDescription(false));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponseDto> handleNullPointerException(NullPointerException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalStateException(IllegalStateException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponseDto> handleNoSuchElementException(NoSuchElementException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("400");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(Exception ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setMessage(ex.getMessage());
        errorResponseDto.setStatus("500");
        errorResponseDto.setPath("/cards/create");
        return ResponseEntity.badRequest().body(errorResponseDto);
    }
}
