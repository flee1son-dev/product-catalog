package dev.flee1son.productcatalog.order.service;


import dev.flee1son.productcatalog.mapper.OrderMapper;
import dev.flee1son.productcatalog.order.dto.OrderItemRequestDto;
import dev.flee1son.productcatalog.order.dto.OrderRequestDto;
import dev.flee1son.productcatalog.order.repository.*;
import dev.flee1son.productcatalog.product.repository.ProductEntity;
import dev.flee1son.productcatalog.product.repository.ProductRepository;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import dev.flee1son.productcatalog.web.exceptions.InsufficientStockException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductRepository productRepository, UserRepository userRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.orderMapper = orderMapper;
    }
    @Transactional
    public Order placeOrder(
            OrderRequestDto request
    ) {
        var user = userRepository.findById(request.userId()).orElseThrow(
                () -> new EntityNotFoundException("User not found")
        );

        if(request.items().isEmpty()){
            throw new IllegalArgumentException("Add at least one item");
        }
        for(OrderItemRequestDto item : request.items()){
            if (item.quantity() <= 0){
                throw new IllegalArgumentException("Quantity must be positive");
            }
        }

        OrderEntity createdOrderEntity = new OrderEntity();
        createdOrderEntity.setUser(user);
        createdOrderEntity.setStatus(OrderStatus.CREATED);
        createdOrderEntity.setOrderDate(LocalDateTime.now());
        createdOrderEntity.setItems(new ArrayList<>());
        orderRepository.save(createdOrderEntity);

        for( OrderItemRequestDto item : request.items()){
            var product = productRepository.findById(item.productId()).orElseThrow(
                    () -> new EntityNotFoundException("Product not found")
            );
            if (product.getStockQuantity() < item.quantity()){
                throw new InsufficientStockException(product.getId());
            }
            product.setStockQuantity(product.getStockQuantity() - item.quantity());
            productRepository.save(product);

            OrderItemEntity createdItemEntity = new OrderItemEntity();
            createdItemEntity.setOrder(createdOrderEntity);
            createdItemEntity.setProduct(product);
            createdItemEntity.setQuantity(item.quantity());
            createdItemEntity.setUnitPrice(product.getPrice());
            orderItemRepository.save(createdItemEntity);
            createdOrderEntity.getItems().add(createdItemEntity);
        }
        return orderMapper.toDomain(createdOrderEntity);
    }

    @Transactional
    public void cancelOrder(
            Long id
    ){
        var order = orderRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Order not found by id=%s".formatted(id))
        );
        if(!OrderStatus.CREATED.equals(order.getStatus())){
            if(order.getStatus().equals(OrderStatus.ARCHIVED)) {
                throw new IllegalStateException("Only a CREATED-status order can be cancelled.");
            }
            if(order.getStatus().equals(OrderStatus.CANCELLED)){
                throw new EntityNotFoundException("Order not found by id=%s".formatted(id));
            }
        }

        for(OrderItemEntity item : order.getItems()){
            ProductEntity product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    @Transactional
    public List<Order> placeOrders(List<OrderRequestDto> requests){
        List<Order> result = new ArrayList<>();
        for( OrderRequestDto request : requests ){
            result.add(placeOrder(request));
        }
        return result;
    }
}
