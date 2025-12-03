package com.example.hexagonal.infrastructure.config;

import com.example.hexagonal.application.port.out.FeatureFlagPort;
import com.example.hexagonal.application.port.out.ShippingCostPort;
import com.example.hexagonal.application.port.out.publisher.EventPublisher;
import com.example.hexagonal.application.service.OrderService;
import com.example.hexagonal.application.port.out.persistence.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public OrderService orderService(
            OrderRepository repo,
            EventPublisher publisher,
            ShippingCostPort shippingPort, // <--- New
            FeatureFlagPort featurePort    // <--- New
    ) {
        return new OrderService(repo, publisher, shippingPort, featurePort);
    }
}
