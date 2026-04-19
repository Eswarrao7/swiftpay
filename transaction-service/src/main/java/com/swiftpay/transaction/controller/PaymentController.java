package com.swiftpay.transaction.controller;

import com.swiftpay.transaction.dto.PaymentRequest;
import com.swiftpay.transaction.entity.Transaction;
import com.swiftpay.transaction.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String createPayment(@RequestBody PaymentRequest request) {

        // 🔥 Convert DTO → Entity
        Transaction txn = new Transaction();
        txn.setTransactionId(request.getTransactionId());
        txn.setSenderId(request.getSenderId());
        txn.setReceiverId(request.getReceiverId());
        txn.setAmount(request.getAmount());

        return paymentService.processPayment(txn);
    }
}