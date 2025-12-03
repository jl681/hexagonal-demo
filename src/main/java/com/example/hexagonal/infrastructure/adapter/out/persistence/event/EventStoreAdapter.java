package com.example.hexagonal.infrastructure.adapter.out.persistence.event;

import com.example.hexagonal.application.port.out.persistence.EventRepositoryPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class EventStoreAdapter implements EventRepositoryPort { // Port defined in Application Layer

    private final SpringDataEventRepository repository;
    private final ObjectMapper objectMapper; // Jackson for JSON serialization

    public EventStoreAdapter(SpringDataEventRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void saveEvent(Object domainEvent) {
        try {
            // 1. Serialize Domain Event to JSON
            String payloadJson = objectMapper.writeValueAsString(domainEvent);
            String typeName = domainEvent.getClass().getSimpleName();

            // 2. Wrap in the Envelope (JPA Entity)
            JpaStoredEvent entity = new JpaStoredEvent(
                    UUID.randomUUID(),
                    typeName,
                    payloadJson,
                    Instant.now()
            );

            // 3. Save to DB
            repository.save(entity);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }
    }
}
