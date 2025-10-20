package com.eazybytes.accounts.exceptions;


import com.eazybytes.accounts.dto.ErrorRespponseDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {



    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ErrorRespponseDto>  handleCustomerAlreadyExistsException(CustomerAlreadyExistsException existsException, WebRequest webRequest){

        ErrorRespponseDto errorRespponseDto=new ErrorRespponseDto(
                webRequest.getDescription(false),  // for false nly wil l get the API information nd if true we get all  many other info like IP address of my client
                HttpStatus.BAD_REQUEST,
                 existsException.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorRespponseDto,HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorRespponseDto>  handleResourceNotFoundsException(ResourceNotFoundException existsException, WebRequest webRequest){

        ErrorRespponseDto errorRespponseDto=new ErrorRespponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                existsException.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorRespponseDto,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorRespponseDto>  handleGlobalException(Exception exception, WebRequest webRequest){

        ErrorRespponseDto errorRespponseDto=new ErrorRespponseDto(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                "mehadi",
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorRespponseDto,HttpStatus.NOT_FOUND);
    }



    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String,String> valiDationError=new HashMap<>();
        List<ObjectError> validationErrorList=ex.getBindingResult().getAllErrors();



        validationErrorList.forEach((error)->{
            String fieldName = ((FieldError) error).getField();
            String defaultMessage = error.getDefaultMessage();
            valiDationError.put(fieldName,defaultMessage);

        });



        return new ResponseEntity<>(valiDationError,HttpStatus.BAD_REQUEST);


    }


}
