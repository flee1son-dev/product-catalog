package dev.flee1son.productcatalog.user.service;

import dev.flee1son.productcatalog.order.service.Order;

import java.util.List;

public record User(
        Long id,
        String name,
        Integer age,
        List<Order> orders
) {
}
