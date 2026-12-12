package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.order.dto.OrderItemDto;
import dev.flee1son.productcatalog.order.repository.OrderItemEntity;
import dev.flee1son.productcatalog.order.service.Order;
import dev.flee1son.productcatalog.order.service.OrderItem;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper {

    public OrderItemEntity toEntity(OrderItem order){
        return new OrderItemEntity(
                order.id(),
                order.order(),
                order.product(),
                order.quantity(),
                order.unitPrice()
        );
    }

    public OrderItem toDomain(OrderItemEntity orderEntity){
        return new OrderItem(
                orderEntity.getId(),
                orderEntity.getOrder(),
                orderEntity.getProduct(),
                orderEntity.getQuantity(),
                orderEntity.getUnitPrice()
        );
    }

    public OrderItemDto toDto(OrderItem order){
        return new OrderItemDto(
                order.id(),
                order.order(),
                order.product(),
                order.quantity(),
                order.unitPrice()
        );
    }

    public OrderItem toDomain(OrderItemDto orderDto){
        return new OrderItem(
                orderDto.id(),
                orderDto.order(),
                orderDto.product(),
                orderDto.quantity(),
                orderDto.unitPrice()
        );
    }
}
