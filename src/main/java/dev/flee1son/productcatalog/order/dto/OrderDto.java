package dev.flee1son.productcatalog.order.dto;

import dev.flee1son.productcatalog.order.repository.OrderStatus;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto (
        @NotNull
        Long id,

        @NotNull
        Long userId,

        @NotEmpty
        List<OrderItemDto> items,

        @NotNull
        LocalDateTime orderDate,

        @NotNull
        OrderStatus status
) {
}
