package com.cat.service;

import com.cat.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {
    TransactionResponse getByReferenceId(String referenceId);
    List<TransactionResponse> getAllTransactions();
    List<TransactionResponse> getByAccountNumber(String accountNumber);
}
