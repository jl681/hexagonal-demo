package com.example.hexagonal.application.port.out.publisher;


import com.example.hexagonal.domain.event.OrderCreatedEvent;

public interface EventPublisher {
    void publish(OrderCreatedEvent event);
}
