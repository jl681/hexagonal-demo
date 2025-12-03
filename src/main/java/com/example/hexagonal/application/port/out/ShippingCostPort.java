package com.example.hexagonal.application.port.out;

import java.math.BigDecimal;

public interface ShippingCostPort {
    BigDecimal getCost(String zipCode);
}
