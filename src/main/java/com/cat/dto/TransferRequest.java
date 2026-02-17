package com.cat.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class TransferRequest {

    @NotBlank(message = "fromAccountNumber is required")
    @Size(min = 6, max = 20, message = "fromAccountNumber must be 6 to 20 chars")
    private String fromAccountNumber;

    @NotBlank(message = "toAccountNumber is required")
    @Size(min = 6, max = 20, message = "toAccountNumber must be 6 to 20 chars")
    private String toAccountNumber;

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01", message = "amount must be >= 0.01")
    private BigDecimal amount;

    public TransferRequest() {}

    public String getFromAccountNumber() { return fromAccountNumber; }
    public void setFromAccountNumber(String fromAccountNumber) { this.fromAccountNumber = fromAccountNumber; }

    public String getToAccountNumber() { return toAccountNumber; }
    public void setToAccountNumber(String toAccountNumber) { this.toAccountNumber = toAccountNumber; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
