package com.example.hexagonal.infrastructure.adapter.out.publisher;


import com.example.hexagonal.application.port.out.publisher.EventPublisher;
import com.example.hexagonal.domain.event.OrderCreatedEvent;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Component
public class SpringEventPublisherAdapter implements EventPublisher {


    // ... constructor ...

    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        // 1. MAP: Domain Event -> Infrastructure DTO
        // We create the DTO *inside* the adapter. The Application never sees it.
        KafkaMessageDTO dto = new KafkaMessageDTO(
                domainEvent.orderId().toString(),
                domainEvent.amount(),
                Instant.now()
        );

        //publish


    }

    // 🔒 Private Inner Class or Package-Private Class
    // This DTO exists ONLY for the infrastructure to format the message.
    private static class KafkaMessageDTO {
        @JsonProperty("id") String id;
        @JsonProperty("val") BigDecimal value;
        @JsonProperty("ts") Instant timestamp;

        public KafkaMessageDTO(String id, BigDecimal value, Instant timestamp) {}
    }
}
