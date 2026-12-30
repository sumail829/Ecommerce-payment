package com.suman.payment;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment create(Long orderId, BigDecimal amount, String key) {
        var existing = repository.findByIdempotencyKey(key); // 1
        if (existing.isPresent()) {
            return existing.get(); // same request again: no new payment
        }

        boolean paid = repository.findByOrderId(orderId).stream()
                .anyMatch(p -> p.getStatus() == PaymentStatus.SUCCESS); // 2
        if (paid) {
            throw new IllegalStateException("Order is already paid");
        }
        var pending = repository.findByOrderId(orderId).stream()
                .filter(p -> p.getStatus() == PaymentStatus.PENDING) // 1
                .findFirst();
        if (pending.isPresent()) {
            return pending.get(); // 2
        }

        return repository.save(new Payment(orderId, amount, key)); // 3
    }
}