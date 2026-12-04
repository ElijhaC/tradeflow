package com.tradeflow.tradeflow.controller;

import com.tradeflow.tradeflow.service.TransactionService;
import com.tradeflow.tradeflow.transaction.Transaction;
import com.tradeflow.tradeflow.transaction.TransactionStatus;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Create a transaction
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction createTransaction(
            @Valid @RequestBody Transaction transaction) {

        return transactionService.createTransaction(transaction);
    }

    // Retrieve all transactions
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    // Retrieve a transaction by ID
    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    // Retrieve transactions by status
    @GetMapping("/status/{status}")
    public List<Transaction> getTransactionsByStatus(
            @PathVariable TransactionStatus status) {

        return transactionService.getTransactionsByStatus(status);
    }

    // Update a transaction
    @PutMapping("/{id}")
    public Transaction updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody Transaction transaction) {

        return transactionService.updateTransaction(id, transaction);
    }

    // Delete a transaction
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
    }
}
