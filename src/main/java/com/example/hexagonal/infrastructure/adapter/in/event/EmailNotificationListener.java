package com.example.hexagonal.infrastructure.adapter.in.event;


import com.example.hexagonal.domain.event.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    @Async
    @EventListener
    public void handleOrderCreated(OrderCreatedEvent event) {
        System.out.println("📧 [MOCK EMAIL] Sending confirmation for Order ID: "
                + event.orderId() + " with amount: " + event.amount());
    }
}
