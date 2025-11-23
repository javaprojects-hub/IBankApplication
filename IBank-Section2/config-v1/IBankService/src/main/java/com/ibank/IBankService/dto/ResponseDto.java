package com.ibank.IBankService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Schema(name = "ResponseDto", description = "ResponseDto")
public class ResponseDto {

    @Schema(description = "status code")
    private String stausCode;
    @Schema(description = "message name")
    private String messageName;

}

