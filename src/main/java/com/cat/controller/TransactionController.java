package com.cat.controller;

import com.cat.dto.TransactionResponse;
import com.cat.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Get all transactions
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAll() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    // Get by referenceId
    @GetMapping("/reference/{referenceId}")
    public ResponseEntity<TransactionResponse> getByReference(@PathVariable String referenceId) {
        return ResponseEntity.ok(transactionService.getByReferenceId(referenceId));
    }

    // Get all transactions for an account (sent or received)
    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> getByAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transactionService.getByAccountNumber(accountNumber));
    }
}
