package com.example.E_library.dto;

import com.example.E_library.Model.TransactionType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionRequest {

    private Long studentId;
    private Long bookId;
    private TransactionType transactionType;
}
