package com.swiftpay.transaction.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String transactionId;
    private String senderId;
    private String receiverId;
    private double amount;
}