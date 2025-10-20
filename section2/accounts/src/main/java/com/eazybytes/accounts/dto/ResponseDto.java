package com.eazybytes.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Data
//@NoArgsConstructor

@Schema(
        name = "Response",
        description = "Schema to hold  successful response Information"
)
public class ResponseDto {

    public String getStatusCode() {
        return statusCode;
    }

//    @Override
//    public String toString() {
//        return "ResponseDto{" +
//                "statusCode='" + statusCode + '\'' +
//                ", statusMessage='" + statusMessage + '\'' +
//                '}';
//    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public String getStatusMessage() {
        return statusMessage;
    }


    @Schema(
            description = "Status code in the response",
            example = "200"
    )
    private String statusCode;



    @Schema(
            description = "Status message in the response",
            example = "Request Passes Successfully"
    )
    private String statusMessage;


    public ResponseDto(String statusCode, String statusMessage){
         this.statusCode=statusCode;
         this.statusMessage=statusMessage;
    }

}
