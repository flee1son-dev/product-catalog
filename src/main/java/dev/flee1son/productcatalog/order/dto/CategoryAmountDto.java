package dev.flee1son.productcatalog.order.dto;

import java.math.BigDecimal;

public record CategoryAmountDto(
        String category,
        BigDecimal amount
) {
}
