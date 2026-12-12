package dev.flee1son.productcatalog.order.service;

import dev.flee1son.productcatalog.order.repository.OrderEntity;
import dev.flee1son.productcatalog.product.repository.ProductEntity;

import java.math.BigDecimal;

public record OrderItem (
    Long id,

    OrderEntity order,

    ProductEntity product,

    Integer quantity,

    BigDecimal unitPrice

){
}
