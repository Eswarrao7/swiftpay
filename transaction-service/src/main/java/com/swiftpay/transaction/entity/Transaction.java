package com.swiftpay.transaction.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;   // ✅ ADD THIS

    private String senderId;
    private String receiverId;
    private double amount;

    private String status;
    private String referenceId;
}