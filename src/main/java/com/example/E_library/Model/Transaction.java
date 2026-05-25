package com.example.E_library.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn
    @JsonIgnoreProperties("Transaction")
    private Book book;

    @ManyToOne
    @JoinColumn
    @JsonIgnoreProperties("Transaction")
    private Student student;

    private TransactionStatus transactionStatus;
    private TransactionType transactionType;

    private Integer Fine;
    @CreationTimestamp
    private Date CreatedOn;
    @UpdateTimestamp
    private Date UpdatedOn;

}
