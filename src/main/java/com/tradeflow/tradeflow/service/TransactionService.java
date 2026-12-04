package com.tradeflow.tradeflow.service;

import com.tradeflow.tradeflow.repository.TransactionRepository;
import com.tradeflow.tradeflow.transaction.Transaction;
import com.tradeflow.tradeflow.transaction.TransactionStatus;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    // Constructor injection
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // Create a transaction
    public Transaction createTransaction(Transaction transaction) {

        validateTransaction(transaction);

        transaction.setId(null);
        transaction.setStatus(TransactionStatus.PENDING);

        return transactionRepository.save(transaction);
    }

    // Retrieve all transactions
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Retrieve a transaction by ID
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Transaction not found: " + id
                ));
    }

    // Retrieve transactions by status
    public List<Transaction> getTransactionsByStatus(TransactionStatus status) {
        return transactionRepository.findByStatus(status);
    }

    // Update a transaction
    @Transactional
    public Transaction updateTransaction(Long id, Transaction updatedTransaction) {

        Transaction existingTransaction = getTransactionById(id);

        validateTransaction(updatedTransaction);

        existingTransaction.setSourceAccount(updatedTransaction.getSourceAccount());
        existingTransaction.setDestinationAccount(updatedTransaction.getDestinationAccount());
        existingTransaction.setAmount(updatedTransaction.getAmount());
        existingTransaction.setCurrency(updatedTransaction.getCurrency());
        existingTransaction.setDescription(updatedTransaction.getDescription());

        return transactionRepository.save(existingTransaction);
    }

    // Delete a transaction
    public void deleteTransaction(Long id) {
        Transaction transaction = getTransactionById(id);
        transactionRepository.delete(transaction);
    }

    // Basic business validation
    private void validateTransaction(Transaction transaction) {

        if (transaction.getSourceAccount() != null
                && transaction.getSourceAccount().equals(
                transaction.getDestinationAccount())) {
            throw new IllegalArgumentException(
                    "Source and destination accounts cannot be the same."
            );
        }

        if (transaction.getAmount() != null
                && transaction.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Transaction amount must be greater than zero."
            );
        }
    }
}