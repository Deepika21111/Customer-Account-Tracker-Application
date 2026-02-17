package com.cat.controller;

import com.cat.dto.AccountCreateRequest;
import com.cat.dto.AccountResponse;
import com.cat.dto.AccountUpdateRequest;
import com.cat.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create account under a customer
    @PostMapping("/customers/{customerId}/accounts")
    public ResponseEntity<AccountResponse> createAccount(@PathVariable Long customerId,
                                                        @Valid @RequestBody AccountCreateRequest request) {
        AccountResponse created = accountService.createAccount(customerId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // View accounts of a customer
    @GetMapping("/customers/{customerId}/accounts")
    public ResponseEntity<List<AccountResponse>> getAccountsByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(accountService.getAccountsByCustomer(customerId));
    }

    // Get account by accountId
    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }

    // Update account details
    @PutMapping("/accounts/{accountId}")
    public ResponseEntity<AccountResponse> updateAccount(@PathVariable Long accountId,
                                                        @Valid @RequestBody AccountUpdateRequest request) {
        return ResponseEntity.ok(accountService.updateAccount(accountId, request));
    }

    // Delete account
    @DeleteMapping("/accounts/{accountId}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.noContent().build();
    }
}
