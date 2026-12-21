package dev.flee1son.productcatalog.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OrderItemDto(

        Long id,

        @NotNull
        Long orderId,

        @NotNull
        Long productId,

        @NotNull
        @Min(1)
        Integer quantity,

        BigDecimal unitPrice
) {
}
