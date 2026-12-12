package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.order.repository.OrderEntity;
import dev.flee1son.productcatalog.order.repository.OrderRepository;
import dev.flee1son.productcatalog.order.service.Order;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private UserRepository userRepository;

    public OrderEntity toEntity(Order order){
        return new OrderEntity(
                order.id(),
                order.user(),
                order.items().stream()
                        .map(orderItemMapper::toEntity)
                        .toList(),
                order.orderDate(),
                order.status()
        );
    }

    public Order toDomain(OrderEntity orderEntity){
        return new Order(
                orderEntity.getId(),
                orderEntity.getUser(),
                orderEntity.getItems().stream()
                        .map(orderItemMapper::toDomain)
                        .toList(),
                orderEntity.getOrderDate(),
                orderEntity.getStatus()
        );
    }

    public OrderDto toDto(Order order){
        return new OrderDto(
                order.id(),
                order.user().getId(),
                order.items().stream()
                        .map(orderItemMapper::toDto)
                        .toList(),
                order.orderDate(),
                order.status()
        );
    }

    public Order toDomain(OrderDto orderDto){
        return new Order(
                orderDto.id(),
                userRepository.findById(orderDto.userId())
                        .orElseThrow(() -> new EntityNotFoundException("User not found")),
                orderDto.items().stream()
                        .map(orderItemMapper::toDomain)
                        .toList(),
                orderDto.orderDate(),
                orderDto.status()
        );
    }
}
