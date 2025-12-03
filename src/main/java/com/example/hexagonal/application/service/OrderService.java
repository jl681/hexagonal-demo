package com.example.hexagonal.application.service;

import com.example.hexagonal.application.port.in.CreateOrderUseCase;
import com.example.hexagonal.application.port.out.FeatureFlagPort;
import com.example.hexagonal.application.port.out.ShippingCostPort;
import com.example.hexagonal.application.port.out.persistence.OrderRepository;
import com.example.hexagonal.application.port.out.publisher.EventPublisher;
import com.example.hexagonal.domain.event.OrderCreatedEvent;
import com.example.hexagonal.domain.model.Order;
import java.math.BigDecimal;
import java.util.UUID;

public class OrderService implements CreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;
    private final ShippingCostPort shippingCostPort;
    private final FeatureFlagPort featureFlagPort;

    public OrderService(OrderRepository orderRepository, EventPublisher eventPublisher,
                        ShippingCostPort shippingCostPort, FeatureFlagPort featureFlagPort)  {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
        this.shippingCostPort = shippingCostPort;
        this.featureFlagPort = featureFlagPort;
    }

    @Override
    public UUID createOrder(BigDecimal amount) {
        // 1. Create Domain Object
        Order order = new Order(UUID.randomUUID(), amount);

        // 2. Persist State
        orderRepository.save(order);

        // 3. Publish Event
        // Ideally, we map the Domain Object to an Event Object here
        OrderCreatedEvent event = new OrderCreatedEvent(order.getId(), order.getAmount());
        eventPublisher.publish(event);

        return order.getId();
    }
}
