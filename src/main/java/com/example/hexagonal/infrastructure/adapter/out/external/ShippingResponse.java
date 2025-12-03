package com.example.hexagonal.infrastructure.adapter.out.external;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

// Public or Package-Private
public class ShippingResponse {

    @JsonProperty("shipping_cost") // Maps to external JSON field
    private String shippingCost;

    @JsonProperty("estimated_days")
    private int days;

    @JsonProperty("amount")
    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }
}
