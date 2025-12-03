package com.example.hexagonal.domain.model;

import com.example.hexagonal.domain.exception.DomainException;
import java.math.BigDecimal;
import java.util.UUID;


public class Order {
    private final UUID id;
    private final BigDecimal amount;
    private String status;

    public Order(UUID id, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainException("Order amount must be positive");
        }
        this.id = id;
        this.amount = amount;
        this.status = "CREATED";
    }

    // Reconstitute from persistence
    public Order(UUID id, BigDecimal amount, String status) {
        this.id = id;
        this.amount = amount;
        this.status = status;
    }

    public void complete() {
        if ("COMPLETED".equals(this.status)) {
            throw new DomainException("Order is already completed");
        }
        this.status = "COMPLETED";
    }

    public UUID getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
}
