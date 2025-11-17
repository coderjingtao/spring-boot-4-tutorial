package com.codeandcry.restapi.driver;

import com.codeandcry.restapi.order.Order;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.retry.RetryException;
import org.springframework.core.retry.RetryPolicy;
import org.springframework.core.retry.RetryTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DriverAssignmentService {

    private final Logger log = LoggerFactory.getLogger(DriverAssignmentService.class);
    private final List<Driver> availableDrivers = new ArrayList<>();
    private final RetryTemplate retryTemplate;
    private final Random random = new Random();

    public DriverAssignmentService(DriverRetryListener driverRetryListener) {
        var retryPolicy = RetryPolicy.builder()
                .maxAttempts(10)
                .delay(Duration.ofMillis(2000))
                .multiplier(1.5)
                .maxDelay(Duration.ofMillis(10000))
                .includes(NoDriverAvailableException.class)
                .build();

        this.retryTemplate = new RetryTemplate(retryPolicy);
        this.retryTemplate.setRetryListener(driverRetryListener);
    }

    @PostConstruct
    public void initDrivers() {
        availableDrivers.addAll(List.of(
                new Driver("1", "Alex Johnson", 4.8),
                new Driver("2", "Maria Garcia", 4.9),
                new Driver("3", "James Wilson", 4.5),
                new Driver("4", "Sarah Chen", 4.7),
                new Driver("5", "Mike Roberts", 4.6)
        ));
    }

    public Driver assignDriver(Order order) throws RetryException {
        final AtomicInteger attempt = new AtomicInteger(0);

        return retryTemplate.execute(() -> {
            int currentAttempt = attempt.incrementAndGet();
            log.info("Attempt #{} to find one available driver for order {}", currentAttempt, order);

            //simulate random driver availability (50% chance of success)
            if(random.nextDouble() > 0.5 || availableDrivers.isEmpty()) {
                throw new NoDriverAvailableException("No drivers available, will retry");
            }

            // Assign a random available driver
            Driver driver = availableDrivers.get(random.nextInt(availableDrivers.size()));
            log.info("Driver {} assigned to Order {}", driver, order);
            return driver;
        });
    }


}
