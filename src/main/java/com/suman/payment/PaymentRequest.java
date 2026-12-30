package com.suman.payment;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PaymentRequest(
    @NotNull Long orderId,
    @NotNull @Positive BigDecimal amount
) {}