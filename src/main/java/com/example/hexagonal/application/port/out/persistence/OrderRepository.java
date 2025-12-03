package com.example.hexagonal.application.port.out.persistence;

import com.example.hexagonal.domain.model.Order;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(UUID id);
}
