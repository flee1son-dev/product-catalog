package dev.flee1son.productcatalog.order.controller;

import dev.flee1son.productcatalog.mapper.OrderMapper;
import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.order.dto.OrderRequestDto;
import dev.flee1son.productcatalog.order.service.OrderService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final Logger log = LoggerFactory.getLogger(OrderController.class);
    private final OrderService orderService;
    private final OrderMapper orderMapper;

    public OrderController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<OrderDto> placeOrder(
            @Valid @RequestBody OrderRequestDto request
            ){
        log.info("Get request for create order: request={}", request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                orderMapper.toDto(orderService.placeOrder(request))
        );
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")

    public ResponseEntity<Void> cancelOrder(
            @PathVariable("id") Long id
    ){
        log.info("Get request for cancel order: id={}", id);
        orderService.cancelOrder(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/placement")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<OrderDto>> placeOrders(
            @Valid @RequestBody List<OrderRequestDto> requests
    ){
        log.info("Get requests for placement orders: requests={}", requests);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                orderService.placeOrders(requests).stream()
                        .map(orderMapper::toDto)
                        .toList()
        );
    }
}
