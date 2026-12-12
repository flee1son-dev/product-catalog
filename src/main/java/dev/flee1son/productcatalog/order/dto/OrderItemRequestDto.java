package dev.flee1son.productcatalog.order.dto;

public record OrderItemRequestDto(
        Long productId,
        Integer quantity
) {
}
