package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.SQLInsert;


@Schema(name = "Customer",
description = "Schema holds Customer and Account information"
)
@Data
public class CustomerDto {

    public CustomerDto(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    @Schema(
            description = "Name of Customer",
            example = "Eazy Bytes"
    )
    @NotEmpty(message = "Name can not be empty or null")
    @Size(min = 5,max = 30, message = "THe length of the customer should be between 5 to 30")
    private String name;

    @Schema(
            description = "email of Customer",
            example = "abc@fmail.com"
    )
    @NotEmpty(message = "Email cannot be empty or null")
    @Email(message = "email address should be valid value")
    private String email;


    @Schema(
            description = "mobile number of Customer",
            example = "1234567890"
    )
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number should be 10 digits")
    @NotEmpty(message = "Mobile Number cannot be empty or null")
    private String mobileNumber;

    @Schema(
            description = "Accounts details  of Customer"
    )
    private AccountsDto accountsDto;

    public AccountsDto getAccountsDto() {
        return accountsDto;
    }

    public void setAccountsDto(AccountsDto accountsDto) {
        this.accountsDto = accountsDto;
    }

    public CustomerDto(String name, String email, String mobileNumber, AccountsDto accountsDto) {
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.accountsDto = accountsDto;
    }
}

