package dev.flee1son.productcatalog.order.service;

import dev.flee1son.productcatalog.order.repository.OrderEntity;
import dev.flee1son.productcatalog.order.repository.OrderRepository;
import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.product.service.Product;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import dev.flee1son.productcatalog.user.repository.UserRepository;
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

    public OrderReportService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;

        this.userRepository = userRepository;
    }

    public List<OrderEntity> getRecentOrders(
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
        );

    }

    public List<OrderRepository.TopProduct> getTop5ByQuantity(){
        return  orderRepository.findTop5ByQuantity();
    };

    public Map<String, BigDecimal> getGlobalAmountByCategory(){
        List<OrderStatus> statuses = List.of(OrderStatus.ARCHIVED, OrderStatus.CREATED);

        List<OrderRepository.CategoryAmount> results = orderRepository.findGlobalAmountByCategory(statuses);

        return results.stream()
                .collect(Collectors.toMap(
                        OrderRepository.CategoryAmount::getCategory,
                        OrderRepository.CategoryAmount::getAmount,
                        (oldValue, newValue) -> newValue
                ));
    }

    public List<UserEntity> getUserByProductCategory(String category){
        return orderRepository.findUserByProductCategory(category);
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
        List<OrderRepository.MothlyAvgCheck> results = orderRepository.findCheckAvgByMonths();

        return results.stream()
                .collect(Collectors.toMap(
                        OrderRepository.MothlyAvgCheck::getMonth,
                        OrderRepository.MothlyAvgCheck::getAvgCheck
                ));
    }

    public List<Product> getProductByLessQuantity(){
        Integer quantity = 10;

        return orderRepository.findProductWhenQuantityLessThan(quantity);
    }

}
