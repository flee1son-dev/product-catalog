package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.order.dto.OrderItemDto;
import dev.flee1son.productcatalog.order.repository.OrderItemEntity;
import dev.flee1son.productcatalog.order.repository.OrderRepository;
import dev.flee1son.productcatalog.order.service.Order;
import dev.flee1son.productcatalog.order.service.OrderItem;
import dev.flee1son.productcatalog.product.repository.ProductRepository;
import org.springframework.stereotype.Component;

@Component
public class OrderItemMapper {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderItemMapper(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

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
                order.order().getId(),
                order.product().getId(),
                order.quantity(),
                order.unitPrice()
        );
    }

    public OrderItem toDomain(OrderItemDto orderDto){
        return new OrderItem(
                orderDto.id(),
                orderRepository.findById(orderDto.orderId()).orElseThrow(),
                productRepository.findById(orderDto.productId()).orElseThrow(),
                orderDto.quantity(),
                orderDto.unitPrice()
        );
    }
}
