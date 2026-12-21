package dev.flee1son.productcatalog.order.dto;

public record TopProductDto(
        Long productId,
        String productName,
        Long totalQuantity
) {
}
