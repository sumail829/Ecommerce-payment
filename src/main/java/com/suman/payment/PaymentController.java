package com.suman.payment;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping              // 1. which HTTP method creates something?
    public Payment create(
            @RequestHeader("Idempotency-Key") String key,
            @Valid @RequestBody PaymentRequest request) {
        return service.create(request.orderId(), request.amount(), key);   // 2
    }
}