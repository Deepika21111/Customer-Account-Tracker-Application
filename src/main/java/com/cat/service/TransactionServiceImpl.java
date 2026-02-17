package com.cat.service;

import com.cat.dto.TransactionResponse;
import com.cat.entity.Transaction;
import com.cat.exception.ResourceNotFoundException;
import com.cat.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public TransactionResponse getByReferenceId(String referenceId) {
        Transaction tx = transactionRepository.findByReferenceId(referenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with referenceId: " + referenceId));
        return toResponse(tx);
    }

    @Override
    public List<TransactionResponse> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<TransactionResponse> getByAccountNumber(String accountNumber) {
        List<Transaction> list = transactionRepository
                .findByFromAccountNumberOrToAccountNumberOrderByCreatedAtDesc(accountNumber, accountNumber);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No transactions found for accountNumber: " + accountNumber);
        }

        return list.stream().map(this::toResponse).toList();
    }

    private TransactionResponse toResponse(Transaction tx) {
        return new TransactionResponse(
                tx.getReferenceId(),
                tx.getType(),
                tx.getAmount(),
                tx.getFromAccountNumber(),
                tx.getToAccountNumber(),
                tx.getCreatedAt()
        );
    }
}
