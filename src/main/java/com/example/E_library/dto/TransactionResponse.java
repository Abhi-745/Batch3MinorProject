package com.example.E_library.dto;

import com.example.E_library.Model.TransactionStatus;
import com.example.E_library.Model.TransactionType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponse {

    private Long transactionId;
    private Long studentId;
    private Long bookId;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private Integer fine;
    private String message;
    private String timestamp;
}
