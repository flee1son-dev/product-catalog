package dev.flee1son.productcatalog.order.service;

import dev.flee1son.productcatalog.mapper.OrderMapper;
import dev.flee1son.productcatalog.mapper.ProductMapper;
import dev.flee1son.productcatalog.mapper.UserMapper;
import dev.flee1son.productcatalog.order.dto.CategoryAmountDto;
import dev.flee1son.productcatalog.order.dto.MonthlyAvgCheckDto;
import dev.flee1son.productcatalog.order.dto.TopProductDto;
import dev.flee1son.productcatalog.order.repository.OrderEntity;
import dev.flee1son.productcatalog.order.repository.OrderRepository;
import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.product.service.Product;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import dev.flee1son.productcatalog.user.service.User;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderReportService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;
    private final UserMapper userMapper;
    private final ProductMapper productMapper;

    public OrderReportService(OrderRepository orderRepository, UserRepository userRepository, OrderMapper orderMapper, UserMapper userMapper, ProductMapper productMapper) {
        this.orderRepository = orderRepository;

        this.userRepository = userRepository;
        this.orderMapper = orderMapper;
        this.userMapper = userMapper;
        this.productMapper = productMapper;
    }

    public List<Order> getRecentOrders(
            Long userId
    ){
        var foundUser = userRepository.findById(userId).orElseThrow(
                () -> new EntityNotFoundException("User not found")
        );
        java.time.LocalDateTime offDate = LocalDateTime.now().minusMonths(1);
        List<OrderStatus> statuses = List.of(OrderStatus.ARCHIVED, OrderStatus.CREATED);

        return orderRepository.findRecentOrders(
                offDate,
                foundUser.getId(),
                statuses
        ).stream().map(orderMapper::toDomain).toList();
    }

    public List<TopProductDto> getTop5ByQuantity(){
        return  orderRepository.findTop5ByQuantity().stream().map(
                topProduct -> new TopProductDto(
                        topProduct.getProductId(),
                        topProduct.getProductName(),
                        topProduct.getTotalQuantity()
                    )
                )
                .toList();
    };

    public Map<String, BigDecimal> getGlobalAmountByCategory(){
        List<OrderStatus> statuses = List.of(OrderStatus.ARCHIVED, OrderStatus.CREATED);

        List<CategoryAmountDto> results = orderRepository.findGlobalAmountByCategory(statuses)
                .stream()
                .map(categoryAmount -> new CategoryAmountDto(
                        categoryAmount.getCategory(),
                        categoryAmount.getAmount()
                )).toList();

        return results.stream()
                .collect(Collectors.toMap(
                        CategoryAmountDto::category,
                        CategoryAmountDto::amount,
                        (oldValue, newValue) -> newValue
                ));
    }

    public List<User> getUserByProductCategory(String category){
        return orderRepository.findUserByProductCategory(category).stream()
                .map(userMapper::toDomain)
                .toList();
    }

    public void archivingOrder(){
        OrderStatus status = OrderStatus.ARCHIVED;
        LocalDateTime offDate = LocalDateTime.now().minusMonths(1);
        List<OrderStatus> statuses = List.of(OrderStatus.ARCHIVED, OrderStatus.CREATED);

        orderRepository.orderArchivingAtAfterMonth(
                statuses,
                status,
                offDate
        );
    }

    public Map<String, BigDecimal> getCheckAvgAmountByMonths(){
        List<MonthlyAvgCheckDto> results = orderRepository.findCheckAvgByMonths().stream()
                .map(
                        monthlyAvgCheck -> new MonthlyAvgCheckDto(
                                monthlyAvgCheck.getMonth(),
                                monthlyAvgCheck.getAvgCheck()
                        )
                )
                .toList();

        return results.stream()
                .collect(Collectors.toMap(
                        MonthlyAvgCheckDto::month,
                        MonthlyAvgCheckDto::avgCheck
                ));
    }

    public List<Product> getProductByLessQuantity(){
        Integer quantity = 10;

        return orderRepository.findProductWhenQuantityLessThan(quantity).stream()
                .map(productMapper::toDomain)
                .toList();
    }

}
