package dev.flee1son.productcatalog.product.service;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Product(
        @Null
        Long id,

        @NotNull @NotBlank
        @Size(max = 100, min = 2)
        String name,

        @NotNull @NotBlank
        String sku,

        @NotNull @NotBlank
        String category,

        @NotNull
        @PositiveOrZero
        BigDecimal price,

        @PositiveOrZero
        @NotNull
        Integer stockQuantity,

        @NotNull
        @PastOrPresent
        LocalDateTime createdAt,

        @Null
        Boolean archived
) {
}
