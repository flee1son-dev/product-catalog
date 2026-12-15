package dev.flee1son.productcatalog.order.dto;

import dev.flee1son.productcatalog.order.repository.OrderEntity;
import dev.flee1son.productcatalog.product.repository.ProductEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

public record OrderItemDto(

        Long id,

        Long orderId,

        Long productId,

        Integer quantity,

        BigDecimal unitPrice
) {
}
