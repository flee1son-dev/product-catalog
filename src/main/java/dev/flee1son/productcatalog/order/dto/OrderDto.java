package dev.flee1son.productcatalog.order.dto;

import dev.flee1son.productcatalog.order.repository.OrderItemEntity;
import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Component;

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
