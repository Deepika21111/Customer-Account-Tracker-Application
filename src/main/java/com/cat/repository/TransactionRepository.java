package com.cat.repository;

import com.cat.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByReferenceId(String referenceId);

    List<Transaction> findByFromAccountNumberOrderByCreatedAtDesc(String fromAccountNumber);

    List<Transaction> findByToAccountNumberOrderByCreatedAtDesc(String toAccountNumber);

    // Convenience: transactions where account was either sender or receiver
    List<Transaction> findByFromAccountNumberOrToAccountNumberOrderByCreatedAtDesc(
            String fromAccountNumber, String toAccountNumber
    );
}
