package com.example.hexagonal.infrastructure.adapter.in.web;

import com.example.hexagonal.application.port.in.CreateOrderUseCase;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @PostMapping
    public UUID createOrder(@RequestBody BigDecimal amount) {
        return createOrderUseCase.createOrder(amount);
    }


}
