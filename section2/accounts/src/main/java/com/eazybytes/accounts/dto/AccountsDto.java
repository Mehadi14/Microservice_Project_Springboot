package com.eazybytes.accounts.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Schema(name = "Accounts",
        description = "Schema holds Accounts information"
)
@Data
public class AccountsDto {


    public AccountsDto(){

    }

    @Schema(
            description = "Account number  of Eazy Bank Account"
    )
    @Pattern(regexp = "(^$|[0-9]{10})",message = "AccountNumber should be 10 digits")
    @NotEmpty(message = "AccountNumber cannot be empty or null")
    private Long accountNumber;

    @Schema(
            description = "Account type iof Eazy bank Account",
            example = "Savings"
    )
    @NotEmpty(message ="AccountType cannot be null ot empty" )
    private String accountType;

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getBranchAddress() {
        return branchAddress;
    }

    public void setBranchAddress(String branchAddress) {
        this.branchAddress = branchAddress;
    }

    public AccountsDto(Long accountNumber, String accountType, String branchAddress) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.branchAddress = branchAddress;
    }

    @Schema(
            description = "Eazy Bank account address"
    )

    @NotEmpty(message = "Branch address cannot be empty or null")
    private String branchAddress;
}
