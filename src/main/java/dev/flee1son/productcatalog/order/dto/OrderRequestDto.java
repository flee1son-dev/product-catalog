package dev.flee1son.productcatalog.order.dto;

import java.util.List;

public record OrderRequestDto(
    Long userId,
    List<OrderItemRequestDto> items
) {
}
