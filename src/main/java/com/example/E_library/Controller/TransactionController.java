package com.example.E_library.Controller;

import com.example.E_library.Services.TransactionService;
import com.example.E_library.dto.TransactionRequest;
import com.example.E_library.dto.TransactionResponse;
import com.example.E_library.Model.TransactionStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/initiate")
    public TransactionResponse initiate(@RequestBody TransactionRequest dto) throws Exception {

        String message = transactionService.initiate(
                dto.getStudentId(),
                dto.getBookId(),
                dto.getTransactionType()
        );

        return TransactionResponse.builder()
                .transactionId(null) // we can fill after adding getLastTransaction()
                .studentId(dto.getStudentId())
                .bookId(dto.getBookId())
                .transactionType(dto.getTransactionType())
                .transactionStatus(TransactionStatus.SUCCESS)
                .fine(0)
                .message(message)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }
}
