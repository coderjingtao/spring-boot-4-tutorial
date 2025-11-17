package com.codeandcry.restapi.restaurant;

import java.math.BigDecimal;

public record MenuItem(
        String id,
        String name,
        String description,
        BigDecimal price,
        String category,
        Boolean available,
        String restaurantId
) {
}
