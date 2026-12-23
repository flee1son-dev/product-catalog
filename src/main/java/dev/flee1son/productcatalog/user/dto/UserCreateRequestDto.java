package dev.flee1son.productcatalog.user.dto;

import jakarta.validation.constraints.*;

public record UserCreateRequestDto(
        @NotNull
        @Size(min = 2, max = 35)
        String name,

        @NotNull @NotBlank
        @Size(min = 5)
        String username,

        @NotNull @NotBlank
        @Size(min = 8)
        String password,

        @NotNull
        @Min(18)
        @Max(150)
        Integer age
) {
}
