package dev.flee1son.productcatalog.user.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequestDto (
        @NotNull
        @Size(min = 2, max = 35)
        String name,

        @NotNull
        @Min(18)
        @Max(150)
        Integer age
) {
}
