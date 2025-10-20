package com.eazybytes.cards.Controller;


import com.eazybytes.cards.Entity.Cards;
import com.eazybytes.cards.constants.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.dto.ErrorResponseDto;
import com.eazybytes.cards.dto.ResponseDto;
import com.eazybytes.cards.service.ICardsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Tag(
        name = "CRUD REST API's for Cards in EazyBank",
        description = "CRUD REST API  in EazyBank to Create ,Update, FETCH AND DELETE card Details"

)
@Validated
@AllArgsConstructor
@RestController
@RequestMapping(path = "/api",produces = {MediaType.APPLICATION_JSON_VALUE})
public class CardsController {


    private ICardsService iCardsService;


    @Operation(
            summary = "Create  Crads REST API",
            description = "REST API to create  new Card inside EazyBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
               responseCode = "500",
                    description = "HTTP Status Internal Server Error",

                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )

   @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@Valid @RequestParam  @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits") String mobileNumber ){

           iCardsService.createCard(mobileNumber);
           return ResponseEntity.status(HttpStatus.CREATED.value())
                   .body(new ResponseDto(CardsConstants.STATUS_201,CardsConstants.MESSAGE_201));
    }




    @Operation(
            summary = "Fetch Card Details  REST API",
             description = "REST API to fetch  card details based on a card number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status Ok"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Exception  Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<CardsDto> fetchCardDetails(@RequestParam  @Pattern(regexp = "^$|[0-9]{10}" ,message = "" +
            "Mobile number must be 10 digits")String mobileNumber ){

        CardsDto cardsDto = iCardsService.fetchCard(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(cardsDto);
    }



    @Operation(
            summary = "Update Cards Details  REST API",
            description ="REST API to update card details based on card number "
    )

    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status ok"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Exception Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Http status Internal Server  Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )


    })
    @PutMapping("/update")
    public  ResponseEntity<ResponseDto> updateCardDetails(@Valid @RequestBody CardsDto cardsDto){
        boolean isUpdate = iCardsService.updateCard(cardsDto);
            if(isUpdate){
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(new ResponseDto(CardsConstants.STATUS_200,CardsConstants.MESSAGE_200));
            }else {
                return ResponseEntity
                        .status(HttpStatus.EXPECTATION_FAILED)
                        .body(new ResponseDto(CardsConstants.STATUS_417,CardsConstants.MESSAGE_417_UPDATE));
            }

    }

    public  ResponseEntity<ResponseDto>  deleteCardDetails(@RequestParam
                                                           @Pattern(regexp = "(^$|[0-9]{10})",
                                                           message = "Mobile number must be 10 digits")
                                                           String mobileNumber){

        boolean isDeleted = iCardsService.deleteCard(mobileNumber);

        if(isDeleted){

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(CardsConstants.STATUS_200,CardsConstants.MESSAGE_200));
        }else {
          return ResponseEntity
                  .status(HttpStatus.EXPECTATION_FAILED)
                  .body(new ResponseDto(CardsConstants.STATUS_417,CardsConstants.MESSAGE_417_DELETE));
        }


    }

}
