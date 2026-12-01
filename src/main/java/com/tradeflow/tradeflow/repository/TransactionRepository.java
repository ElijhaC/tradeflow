package com.tradeflow.tradeflow.repository;

import com.tradeflow.tradeflow.transaction.Transaction;
import com.tradeflow.tradeflow.transaction.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByStatus(TransactionStatus status);
}
