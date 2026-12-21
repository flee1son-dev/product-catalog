package dev.flee1son.productcatalog.order.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequestDto(
    @NotNull
    Long userId,
    @NotEmpty
    List<OrderItemRequestDto> items
) {
}
