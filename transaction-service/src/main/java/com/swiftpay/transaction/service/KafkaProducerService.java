package com.swiftpay.transaction.service;

import com.swiftpay.transaction.entity.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, Transaction> kafkaTemplate;

    private static final String TOPIC = "payment-topic";

    public void sendPaymentEvent(Transaction txn) {
        kafkaTemplate.send(TOPIC, txn);
    }
}