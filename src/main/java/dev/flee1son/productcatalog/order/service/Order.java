package dev.flee1son.productcatalog.order.service;


import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.user.repository.UserEntity;

import java.time.LocalDateTime;
import java.util.List;

public record Order(
        Long id,
        UserEntity user,
        List<OrderItem> items,
        LocalDateTime orderDate,
        OrderStatus status


) {
}
