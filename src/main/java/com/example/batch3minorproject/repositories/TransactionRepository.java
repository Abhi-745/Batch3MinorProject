package com.example.batch3minorproject.repositories;

import com.example.batch3minorproject.models.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Transaction findTopByBookAndStudentAndTransactionTypeAndStatusOrderByIdDesc(Book book, Student student, TransactionType transactionType, TransactionStatus transactionStatus);
}
