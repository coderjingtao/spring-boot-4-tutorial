package com.codeandcry.restapi.restaurant;

import com.codeandcry.restapi.order.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalTime;

@Service
public class RestaurantNotificationService {

    private static final Logger log = LoggerFactory.getLogger(RestaurantNotificationService.class);

    /**
     * Only 3 notifications sent at a time, others queued.
     * @param order customer order
     */
    @ConcurrencyLimit(3)
    public void notifyRestaurant(Order order) {
        LocalTime startTime = LocalTime.now();

        log.info("📢 [CONCURRENT] Sending notification to restaurant for order {} (Thread: {})",
                order.id(), Thread.currentThread().getName());
        //simulate notification taking time
        simulateDelay(Duration.ofSeconds(2));

        LocalTime endTime = LocalTime.now();

        log.info("✅ [CONCURRENT] Notification sent for order {} (took {}ms)",
                order.id(), Duration.between(startTime, endTime).toMillis());
    }

    private void simulateDelay(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
