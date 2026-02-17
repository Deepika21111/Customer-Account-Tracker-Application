package com.cat.service;

import com.cat.dto.TransferRequest;
import com.cat.dto.TransferResponse;
import com.cat.entity.Account;
import com.cat.entity.Transaction;
import com.cat.exception.BadRequestException;
import com.cat.exception.ResourceNotFoundException;
import com.cat.repository.AccountRepository;
import com.cat.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TransferServiceImpl implements TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransferServiceImpl(AccountRepository accountRepository,
                               TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public TransferResponse transferFunds(TransferRequest request) {
        String fromAcc = request.getFromAccountNumber().trim();
        String toAcc = request.getToAccountNumber().trim();

        if (fromAcc.equalsIgnoreCase(toAcc)) {
            throw new BadRequestException("fromAccountNumber and toAccountNumber cannot be same");
        }

        BigDecimal amount = request.getAmount();
        if (amount == null || amount.compareTo(new BigDecimal("0.01")) < 0) {
            throw new BadRequestException("amount must be >= 0.01");
        }

        Account from = accountRepository.findByAccountNumber(fromAcc)
                .orElseThrow(() -> new ResourceNotFoundException("From account not found: " + fromAcc));

        Account to = accountRepository.findByAccountNumber(toAcc)
                .orElseThrow(() -> new ResourceNotFoundException("To account not found: " + toAcc));

        if (!Boolean.TRUE.equals(from.getActive())) {
            throw new BadRequestException("From account is inactive: " + fromAcc);
        }
        if (!Boolean.TRUE.equals(to.getActive())) {
            throw new BadRequestException("To account is inactive: " + toAcc);
        }

        if (from.getBalance().compareTo(amount) < 0) {
            throw new BadRequestException("Insufficient balance in from account: " + fromAcc);
        }

        // Debit/Credit
        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        // Save updates
        accountRepository.save(from);
        accountRepository.save(to);

        // Save transaction history
        String refId = "TXN-" + UUID.randomUUID().toString().replace("-", "")
                .substring(0, 16).toUpperCase();

        Transaction tx = new Transaction();
        tx.setReferenceId(refId);
        tx.setType("TRANSFER");
        tx.setAmount(amount);
        tx.setFromAccountNumber(fromAcc);
        tx.setToAccountNumber(toAcc);
        tx.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(tx);

        return new TransferResponse(
                refId,
                fromAcc,
                toAcc,
                amount,
                from.getBalance(),
                to.getBalance(),
                tx.getCreatedAt()
        );
    }
}
