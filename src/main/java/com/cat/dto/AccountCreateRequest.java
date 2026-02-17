package com.cat.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class AccountCreateRequest {

    @NotBlank(message = "accountNumber is required")
    @Size(min = 6, max = 20, message = "accountNumber must be 6 to 20 chars")
    private String accountNumber;

    @NotBlank(message = "accountType is required")
    private String accountType; // SAVINGS / CURRENT

    @NotNull(message = "openingBalance is required")
    @DecimalMin(value = "0.00", message = "openingBalance must be >= 0")
    private BigDecimal openingBalance;

    public AccountCreateRequest() {}

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public BigDecimal getOpeningBalance() { return openingBalance; }
    public void setOpeningBalance(BigDecimal openingBalance) { this.openingBalance = openingBalance; }
}
