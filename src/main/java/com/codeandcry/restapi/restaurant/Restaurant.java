package com.codeandcry.restapi.restaurant;

import java.util.List;

public record Restaurant(
        String id,
        String name,
        String cuisine,
        Double rating,
        String address,
        List<String> menuItemIds
) {
}
