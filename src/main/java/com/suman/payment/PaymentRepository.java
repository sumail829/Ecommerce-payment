package com.suman.payment;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    // 1. find a payment by its idempotency key
    Optional<Payment> findByIdempotencyKey(String idempotencyKey);

    // 2. find all payments (attempts) for one order
    List<Payment> findByOrderId(Long orderId);
}