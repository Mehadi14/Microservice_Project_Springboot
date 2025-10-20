package com.eazybytes.accounts.Controller;


import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ErrorRespponseDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

@RestController
//@AllArgsConstructor  // doing constructor autowired
@RequestMapping(path = "/api",produces = {MediaType.APPLICATION_JSON_VALUE} )  //prefix path  /api/v1 versioning
// return type  data format from ur Rest APi.  ,produces = {MediaType.APPLICATION_JSON_VALUE}
@Validated // perform the all validation on my all Rest Api's

@Tag(
        name = "CRUD REST APIS's  for Accounts in EazyBank",
        description = "CRUD REST APIS's  for Accounts in EazyBank to create ,update , get and delete account details"
)
public class AccountsController {


    @Autowired
    private IAccountsService iAccountsService;  // doing constructor autowired

       @Operation(
               summary = "Create Account Rest API",
               description = "REST API to create new Customer and Account inside the EazyBank "
       )
       // to commicate actually aur response
       @ApiResponse(
               responseCode = "201",
               description = "HTTP status Created"
       )
       @PostMapping("/create")  //Valid to perform vALIDATION which we metioned in the Dto
       public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto){
       iAccountsService.createAccount(customerDto);
            return ResponseEntity.status(HttpStatus.CREATED)
//                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
       }


    @Operation(
            summary = "Fetch Account Details Rest API",
            description = "REST API to fetch  Customer and Account details based on  the mobile number"
    )
    // to commicate actually aur response
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status OK"
    )
       @GetMapping("/fetch")
       public ResponseEntity<CustomerDto> fetchAccountDetails(@RequestParam   @Pattern(regexp = "(^$|[0-9]{10})",message = "MObile number should be 10 digits")
                                                                     @NotEmpty(message = "Mobile Number cannot be empty or null") String mobileNumber){
           CustomerDto customerDto = iAccountsService.fetchAccount(mobileNumber);

           return ResponseEntity.status(HttpStatus.OK).body(customerDto);

       }


    @Operation(
            summary = "Update Account Details Rest API",
            description = "REST API to update  Customer and Account details based on  the mobile number"
    )
    // to commicate actually aur response
    @ApiResponses({

            @ApiResponse(
                    responseCode = "200",
                         description = "HTTP status Ok"
            ),
            @ApiResponse(

                    responseCode = "417",
                    description = "Expectational Failed"

            ),
             @ApiResponse(
                     responseCode ="500",
                     description = "HTTP status Internal server error",
                     content = @Content(
                             schema = @Schema(implementation = ErrorRespponseDto.class) //to sacn the if the scan is nit happend fron the spring for OpApi docj swaggwer

                     )
             )
         })
       @PutMapping("/update")
       public ResponseEntity<ResponseDto> updateAccountDetails( @Valid @RequestBody CustomerDto customerDto){
           boolean isUpdated = iAccountsService.updateAccount(customerDto);
           if(isUpdated){
               return ResponseEntity.status(HttpStatus.OK)
                       .body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
           }else {
               return  ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                       .body(new ResponseDto(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
           }
       }



    @Operation(
            summary = "Delete Account Details Rest API",
            description = "REST API to Delete   Customer and Account details based on  the mobile number"
    )
    // to commicate actually aur response
    @ApiResponses({

            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP status Ok"
            ),
            @ApiResponse(
                    responseCode ="500",
                    description = "HTTP status Internal server error"
            )
    })
       @DeleteMapping("/delete")
       public ResponseEntity<ResponseDto> deleteAccount(@RequestParam  @Pattern(regexp = "(^$|[0-9]{10})",message = "MObile number should be 10 digits")
                                                               @NotEmpty(message = "Mobile Number cannot be empty or null") String mobileNumber){
           boolean isDeleted= iAccountsService.deleteAccount(mobileNumber);

           if(isDeleted){

               return ResponseEntity.status(HttpStatus.OK)
                       .body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));

           }else {
               return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                       .body(new ResponseDto(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
           }
       }


}
