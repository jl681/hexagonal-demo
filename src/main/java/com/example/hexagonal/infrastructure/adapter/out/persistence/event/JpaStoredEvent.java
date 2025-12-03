package com.example.hexagonal.infrastructure.adapter.out.persistence.event;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "event_store")
public class JpaStoredEvent {

    @Id
    private UUID id; // Unique ID for this specific event occurrence

    @Column(nullable = false)
    private String eventType; // e.g., "OrderCreatedEvent"

    @Lob
    @Column(nullable = false)
    private String payload; // The JSON representation of the Domain Event

    @Column(nullable = false)
    private Instant occurredOn;

    @Column(nullable = false)
    private boolean published = false; // Track if sent to Kafka yet

    // Constructors, Getters, Setters
    public JpaStoredEvent() {}

    public JpaStoredEvent(UUID id, String eventType, String payload, Instant occurredOn) {
        this.id = id;
        this.eventType = eventType;
        this.payload = payload;
        this.occurredOn = occurredOn;
    }
}
