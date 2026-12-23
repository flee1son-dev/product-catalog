package dev.flee1son.productcatalog.user.service;

import dev.flee1son.productcatalog.order.service.Order;
import dev.flee1son.productcatalog.user.repository.UserRoles;

import java.util.List;

public record User(
        Long id,
        String name,
        String username,
        String password,
        Integer age,
        List<Order> orders,
        UserRoles role
) {
}
