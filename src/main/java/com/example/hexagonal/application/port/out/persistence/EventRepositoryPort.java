package com.example.hexagonal.application.port.out.persistence;

public interface EventRepositoryPort {

    void saveEvent(Object event);
}
