package dev.flee1son.productcatalog.order.controller;

import dev.flee1son.productcatalog.mapper.OrderMapper;
import dev.flee1son.productcatalog.mapper.ProductMapper;
import dev.flee1son.productcatalog.mapper.UserMapper;
import dev.flee1son.productcatalog.order.dto.CategoryAmountDto;
import dev.flee1son.productcatalog.order.dto.MonthlyAvgCheckDto;
import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.order.dto.TopProductDto;
import dev.flee1son.productcatalog.order.service.OrderReportService;
import dev.flee1son.productcatalog.product.dto.ProductDto;
import dev.flee1son.productcatalog.user.dto.UserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders/report")
public class OrderReportController {
    private final Logger log = LoggerFactory.getLogger(OrderReportController.class);
    private final OrderReportService orderReportService;
    private final OrderMapper orderMapper;
    private final UserMapper userMapper;
    private final ProductMapper productMapper;

    public OrderReportController(OrderReportService orderReportService, OrderMapper orderMapper, UserMapper userMapper, ProductMapper productMapper) {
        this.orderReportService = orderReportService;
        this.orderMapper = orderMapper;
        this.userMapper = userMapper;
        this.productMapper = productMapper;
    }

    @GetMapping("/recent/{id}")
    public ResponseEntity<List<OrderDto>> getRecentOrdersByUser(
            @PathVariable("id") Long userId
    ){
        log.info("Get report request for recent orders by user: userId={}", userId);

        return ResponseEntity.status(HttpStatus.OK).body(
                orderReportService.getRecentOrders(userId).stream()
                        .map(orderMapper::toDto)
                        .toList()
        );
    }

    @GetMapping("/top")
    public ResponseEntity<List<TopProductDto>> getTop5ProductByQuantity(){
        log.info("Get report request for top 5 products by quantity");

        return ResponseEntity.status(HttpStatus.OK).body(orderReportService.getTop5ByQuantity());
    }

    @GetMapping("/amount")
    public ResponseEntity<Map<String, BigDecimal>> getGlobalAmountByCategories(){
        log.info("Get report request for global amount by categories");

        return ResponseEntity.status(HttpStatus.OK).body(orderReportService.getGlobalAmountByCategory());
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getUsersByCategories(
            @RequestParam String category
    ){
        log.info("Get report request for users has orders by categories");

        var response = orderReportService.getUserByProductCategory(category).stream()
                .map(userMapper::toDto)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/amount/months")
    public ResponseEntity<Map<String, BigDecimal>> getAvgAmountByMonths(){
        log.info("Get report request for check avg amount by months");

        return ResponseEntity.status(HttpStatus.OK).body(
                orderReportService.getCheckAvgAmountByMonths()
        );
    }

    @GetMapping("/less")
    public ResponseEntity<List<ProductDto>> getProductByLessQuantity(){
        log.info("Get report request for product by less quantity");

        return ResponseEntity.status(HttpStatus.OK).body(
                orderReportService.getProductByLessQuantity().stream()
                        .map(productMapper::toDto)
                        .toList()
        );
    }

}
