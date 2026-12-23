package dev.flee1son.productcatalog.user.dto;

import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.user.repository.UserRoles;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record UserResponseDto(
        Long id,

        @NotNull
        @Size(min = 2, max = 35)
        String name,

        @NotNull
        @Size(min = 5)
        String username,

        @NotNull
        @Min(18)
        @Max(150)
        Integer age,

        List<OrderDto> orders,

        @NotNull
        UserRoles role
){
}
