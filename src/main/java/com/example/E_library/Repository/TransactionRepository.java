package com.example.E_library.Repository;

import com.example.E_library.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {


    Transaction findTopByBookAndStudentAndTransactionTypeAndTransactionStatus(Book book, Student student, TransactionType transactionType, TransactionStatus transactionStatus);
}
