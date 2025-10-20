package com.eazybytes.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Schema(
        name = "ErrorResponse",
        description = "Schema to Hold the Error response"
)
public class ErrorRespponseDto {


    @Schema(
           description = "API path invoke by the  client"
    )
    private String apiPath;

    @Schema(
            description = "Error code  representing the  error  happened"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Error message respresenting the error mesage"
    )
    private String errorMessage;

    private LocalDateTime errorTime;


    public ErrorRespponseDto(String apiPath, HttpStatus errorCode, String errorMessage, LocalDateTime errorTime) {
        this.apiPath = apiPath;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.errorTime = errorTime;
    }
}
