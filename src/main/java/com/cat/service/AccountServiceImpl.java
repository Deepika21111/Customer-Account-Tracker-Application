package com.cat.service;

import com.cat.dto.AccountCreateRequest;
import com.cat.dto.AccountResponse;
import com.cat.dto.AccountUpdateRequest;
import com.cat.entity.Account;
import com.cat.entity.Customer;
import com.cat.exception.BadRequestException;
import com.cat.exception.ResourceNotFoundException;
import com.cat.repository.AccountRepository;
import com.cat.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountServiceImpl(AccountRepository accountRepository,
                              CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public AccountResponse createAccount(Long customerId, AccountCreateRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new BadRequestException("Account number already exists: " + request.getAccountNumber());
        }

        String type = request.getAccountType().trim().toUpperCase();
        if (!type.equals("SAVINGS") && !type.equals("CURRENT")) {
            throw new BadRequestException("accountType must be SAVINGS or CURRENT");
        }

        BigDecimal opening = request.getOpeningBalance();
        if (opening.compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("openingBalance must be >= 0");
        }

        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setAccountType(type);
        account.setBalance(opening);
        account.setActive(true);
        account.setCustomer(customer);

        Account saved = accountRepository.save(account);
        return toResponse(saved);
    }

    @Override
    public AccountResponse updateAccount(Long accountId, AccountUpdateRequest request) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));

        String type = request.getAccountType().trim().toUpperCase();
        if (!type.equals("SAVINGS") && !type.equals("CURRENT")) {
            throw new BadRequestException("accountType must be SAVINGS or CURRENT");
        }

        account.setAccountType(type);
        if (request.getActive() != null) {
            account.setActive(request.getActive());
        }

        Account saved = accountRepository.save(account);
        return toResponse(saved);
    }

    @Override
    public void deleteAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));
        accountRepository.delete(account);
    }

    @Override
    public AccountResponse getAccountById(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));
        return toResponse(account);
    }

    @Override
    public List<AccountResponse> getAccountsByCustomer(Long customerId) {
        // Ensure customer exists (nice error)
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        }

        return accountRepository.findByCustomerId(customerId).stream()
                .map(this::toResponse)
                .toList();
    }

    private AccountResponse toResponse(Account a) {
        return new AccountResponse(
                a.getId(),
                a.getAccountNumber(),
                a.getAccountType(),
                a.getBalance(),
                a.getActive(),
                a.getCreatedAt(),
                a.getCustomer().getId()
        );
    }
}
