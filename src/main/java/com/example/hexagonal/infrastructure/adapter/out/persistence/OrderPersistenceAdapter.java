package com.example.hexagonal.infrastructure.adapter.out.persistence;

import com.example.hexagonal.application.port.out.persistence.OrderRepository;
import com.example.hexagonal.domain.model.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class OrderPersistenceAdapter implements OrderRepository {

    private final SpringDataOrderRepository springDataOrderRepository;

    public OrderPersistenceAdapter(SpringDataOrderRepository springDataOrderRepository) {
        this.springDataOrderRepository = springDataOrderRepository;
    }

    @Override
    public void save(Order order) {
        JpaOrderEntity entity = new JpaOrderEntity(
            order.getId(), 
            order.getAmount(), 
            order.getStatus()
        );
        springDataOrderRepository.save(entity);
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return springDataOrderRepository.findById(id)
            .map(entity -> new Order(
                entity.getId(), 
                entity.getAmount(), 
                entity.getStatus())
            );
    }
}
