package dev.flee1son.productcatalog.demo;

import dev.flee1son.productcatalog.mapper.OrderMapper;
import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.order.dto.OrderRequestDto;
import dev.flee1son.productcatalog.order.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Profile("demo")
@RequestMapping("/demo/orders")
public class OrderServiceTester {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderService orderService;

    private final Logger log = LoggerFactory.getLogger(OrderServiceTester.class);

    @PostMapping
    public ResponseEntity<OrderDto> placeOrder(
            @RequestBody OrderRequestDto request
        ){
        log.info("Get request for place order: request={}", request);
        var order = orderService.placeOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderMapper.toDto(order));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> cancelOrder(
            @PathVariable("id") Long id
    ){
        log.info("Get request for cancel order: id={}",id);
        orderService.cancelOrder(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/placement")
    public ResponseEntity<List<OrderDto>> placeOrders(
            @RequestBody List<OrderRequestDto> requests
    ){
        log.info("Get requests for placement orders: list requests={}", requests);
        var orders = orderService.placeOrders(requests);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        orders.stream()
                                .map(orderMapper::toDto)
                                .toList()
                );
    }
}
