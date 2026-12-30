package com.suman.payment;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id")
    private Long orderId;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(name = "idempotency_key")
    private String idempotencyKey;

    @Column(name = "created_at", insertable = false, updatable = false)
    private java.time.Instant createdAt; // the database fills this in

    protected Payment() {
    }

    // your turn
    public Payment(Long orderId, BigDecimal amount, String idempotency_key) {
        this.orderId = orderId;
        this.amount = amount;
        this.idempotencyKey = idempotency_key;
        this.status = PaymentStatus.PENDING; 
    }

    public void markSuccess() {
        if (status != PaymentStatus.PENDING) {
            throw new IllegalStateException("Only pending payments can succeed");
        }
        status = PaymentStatus.SUCCESS;
    }

    public void markFailed() {
        if (status != PaymentStatus.PENDING) {
            throw new IllegalStateException("Only pending payments can fail");
        }
        status = PaymentStatus.FAILED;
    }

    public void refund() {
        if (status != PaymentStatus.SUCCESS) {
            throw new IllegalStateException("Payment is not Success");
        }
        status = PaymentStatus.REFUNDED;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}