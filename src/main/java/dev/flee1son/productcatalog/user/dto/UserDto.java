package dev.flee1son.productcatalog.user.dto;

import dev.flee1son.productcatalog.order.dto.OrderDto;

import java.util.List;

public record UserDto (
        Long id,
        String name,
        Integer age,
        List<OrderDto> orders
){
}
