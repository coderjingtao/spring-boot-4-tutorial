package com.codeandcry.restapi.order;

import java.math.BigDecimal;
import java.util.List;

public record Order(
        String id,
        String customerId,
        String restaurantId,
        List<String> items,
        BigDecimal totalAmount,
        String paymentId,
        String paymentConfirmation,
        OrderStatus status
) {

    public enum OrderStatus {
        PENDING,
        CONFIRMED,
        PREPARING,
        OUT_FOR_DELIVERY,
        DELIVERED,
        CANCELED
    }

    //For new Order
    public Order(String id, String customerId, String restaurantId,
                 List<String> items, BigDecimal totalAmount, String paymentId) {
        this(id, customerId, restaurantId, items, totalAmount, paymentId, null, OrderStatus.PENDING);
    }

    // Convenience method to create a copy with updated payment confirmation
    public Order withPaymentConfirmation(String paymentConfirmation) {
        return new Order(id, customerId, restaurantId, items, totalAmount, paymentId, paymentConfirmation, status);
    }

    // Convenience method to create a copy with updated status
    public Order withStatus(OrderStatus status) {
        return new Order(id, customerId, restaurantId, items, totalAmount, paymentId, paymentConfirmation, status);
    }
}
