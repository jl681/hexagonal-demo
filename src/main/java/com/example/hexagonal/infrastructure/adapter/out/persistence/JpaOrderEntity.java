package com.example.hexagonal.infrastructure.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class JpaOrderEntity {
    
    @Id
    private UUID id;
    private BigDecimal amount;
    private String status;

    public JpaOrderEntity() {}

    public JpaOrderEntity(UUID id, BigDecimal amount, String status) {
        this.id = id;
        this.amount = amount;
        this.status = status;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
