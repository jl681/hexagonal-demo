package com.example.hexagonal.infrastructure.adapter.out.persistence.event;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataEventRepository  extends JpaRepository<JpaStoredEvent, UUID> {
}
