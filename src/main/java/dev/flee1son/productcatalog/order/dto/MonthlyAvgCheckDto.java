package dev.flee1son.productcatalog.order.dto;

import java.math.BigDecimal;

public record MonthlyAvgCheckDto(
        String month,
        BigDecimal avgCheck
) {
}
