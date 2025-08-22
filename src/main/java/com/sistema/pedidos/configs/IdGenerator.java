package com.sistema.pedidos.configs;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class IdGenerator {
    private AtomicInteger counter = new AtomicInteger(0);
    private LocalDate lastReset = LocalDate.now();

    public synchronized int getNextId() {
        LocalDate today = LocalDate.now();
        if (!today.equals(lastReset)) {
            counter.set(0);
            lastReset = today;
        }
        return counter.incrementAndGet();
    }
}
