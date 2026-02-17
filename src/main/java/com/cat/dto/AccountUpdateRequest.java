package com.cat.dto;

import jakarta.validation.constraints.NotBlank;

public class AccountUpdateRequest {

    @NotBlank(message = "accountType is required")
    private String accountType; // SAVINGS / CURRENT

    private Boolean active;

    public AccountUpdateRequest() {}

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
