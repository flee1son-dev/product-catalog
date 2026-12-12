package dev.flee1son.productcatalog.order.dto;

import dev.flee1son.productcatalog.order.repository.OrderItemEntity;
import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto (
        @Null
        Long id,

        Long userId,

        List<OrderItemDto> items,

        LocalDateTime orderDate,

        OrderStatus status
) {
}
