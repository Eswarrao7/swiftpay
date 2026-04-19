package com.swiftpay.transaction.service;

import com.swiftpay.transaction.entity.Transaction;
import com.swiftpay.transaction.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class PaymentService {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public String processPayment(Transaction transaction) {

        String key = "txn:" + transaction.getTransactionId();

        // 🔴 Idempotency check
        Boolean exists = redisTemplate.hasKey(key);

        if (Boolean.TRUE.equals(exists)) {
            return "Duplicate Transaction - Ignored";
        }

        // ✅ Store key in Redis (TTL 10 mins)
        redisTemplate.opsForValue().set(key, "processed", 10, TimeUnit.MINUTES);

        // ✅ Set transaction details
        transaction.setStatus("SUCCESS");
        transaction.setReferenceId(UUID.randomUUID().toString());

        // ✅ Save to DB
        repository.save(transaction);

        // ✅ Send event to Kafka
        kafkaProducerService.sendPaymentEvent(transaction);

        return "Payment Processed Successfully";
    }
}