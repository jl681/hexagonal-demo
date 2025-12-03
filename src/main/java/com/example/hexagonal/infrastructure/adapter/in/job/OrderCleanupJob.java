package com.example.hexagonal.infrastructure.adapter.in.job;

import com.example.hexagonal.application.port.in.CancelExpiredOrdersUseCase;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderCleanupJob {

    private final CancelExpiredOrdersUseCase useCase; // <--- Input Port

    @Scheduled(cron = "0 0 0 * * *")
    public void run() {
        useCase.cancelExpiredOrders();
    }
}
