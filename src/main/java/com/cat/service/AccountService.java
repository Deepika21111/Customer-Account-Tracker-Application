package com.cat.service;

import com.cat.dto.AccountCreateRequest;
import com.cat.dto.AccountResponse;
import com.cat.dto.AccountUpdateRequest;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(Long customerId, AccountCreateRequest request);
    AccountResponse updateAccount(Long accountId, AccountUpdateRequest request);
    void deleteAccount(Long accountId);
    AccountResponse getAccountById(Long accountId);
    List<AccountResponse> getAccountsByCustomer(Long customerId);
}
