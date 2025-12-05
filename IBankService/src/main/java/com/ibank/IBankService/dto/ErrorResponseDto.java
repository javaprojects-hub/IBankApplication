package com.ibank.IBankService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class ErrorResponseDto {
    private int statusCode;
    private String message;
    private String path;
    private LocalDateTime timestamp;
}
