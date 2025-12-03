package com.example.hexagonal.application.port.out;

public interface FeatureFlagPort {
    boolean isDiscountEnabled(String userId);
}
