package dev.flee1son.productcatalog.demo.orders;

import dev.flee1son.productcatalog.AbstractTest;
import dev.flee1son.productcatalog.order.dto.OrderDto;
import dev.flee1son.productcatalog.order.dto.OrderItemRequestDto;
import dev.flee1son.productcatalog.order.dto.OrderRequestDto;
import dev.flee1son.productcatalog.order.repository.OrderItemRepository;
import dev.flee1son.productcatalog.order.repository.OrderRepository;
import dev.flee1son.productcatalog.order.repository.OrderStatus;
import dev.flee1son.productcatalog.order.service.OrderService;
import dev.flee1son.productcatalog.product.repository.ProductRepository;
import dev.flee1son.productcatalog.product.service.Product;
import dev.flee1son.productcatalog.product.service.ProductService;
import dev.flee1son.productcatalog.user.dto.UserRequestDto;
import dev.flee1son.productcatalog.user.repository.UserRepository;
import dev.flee1son.productcatalog.user.service.User;
import dev.flee1son.productcatalog.user.service.UserService;
import dev.flee1son.productcatalog.web.exceptions.InsufficientStockException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ActiveProfiles({"test", "demo"})
class OrderServiceTesterTest extends AbstractTest {

    @Autowired
    private UserService userService;
    @Autowired
    private ProductService productService;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderService orderService;

    @Test
    void shouldSuccessPlaceOrder() throws Exception {
        User user = createDummyUser();
        Product product = productService.createProduct(new Product(
                null,
                "some-product-name",
                "100000000",
                "some-category",
                new BigDecimal("100"),
                10,
                LocalDateTime.now(),
                null
        ));

        var order = new OrderRequestDto(
                user.id(),
                List.of(new OrderItemRequestDto(
                        product.id(),
                        2
                ))
        );

        var orderJson = objectMapper.writeValueAsString(order);

        var createdOrderJson = mockMvc.perform(
                post("/demo/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderJson)
        )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        var orderDtoResponse = objectMapper.readValue(createdOrderJson, OrderDto.class);

        Assertions.assertNotNull(orderDtoResponse.id());
        Assertions.assertEquals(OrderStatus.CREATED, orderDtoResponse.status());
        Assertions.assertTrue(orderRepository.existsById(orderDtoResponse.id()));
        Assertions.assertEquals(8, productRepository.findById(product.id()).orElseThrow().getStockQuantity());
    }

    @Test
    void shouldUnsuccessPlaceOrderWhenInsufficientStockException() throws Exception {
        User user = createDummyUser();
        Product product = productService.createProduct(new Product(
                null,
                "some-product-name",
                "100000000",
                "some-category",
                new BigDecimal("100"),
                1,
                LocalDateTime.now(),
                null
        ));

        var order = new OrderRequestDto(
                user.id(),
                List.of(new OrderItemRequestDto(
                        product.id(),
                        2
                ))
        );

        var orderJson = objectMapper.writeValueAsString(order);

        var createdOrderJson = mockMvc.perform(
                        post("/demo/orders")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(orderJson)
                )
                .andExpect(status().is(409));
        Assertions.assertThrows(InsufficientStockException.class, () -> orderService.placeOrder(order));
        Assertions.assertEquals(0, orderRepository.count());
    }

    @Test
    void shouldSuccessCancelOrder() throws Exception {
        User user = createDummyUser();
        Product product = productService.createProduct(new Product(
                null,
                "some-product-name",
                "100000000",
                "some-category",
                new BigDecimal("100"),
                10,
                LocalDateTime.now(),
                null
        ));

        var order = orderService.placeOrder(new OrderRequestDto(
                user.id(),
                List.of(new OrderItemRequestDto(
                        product.id(),
                        2
                ))));

        Assertions.assertEquals(8, productRepository.findById(product.id()).orElseThrow().getStockQuantity());

        mockMvc.perform(
                put("/demo/orders/{id}", order.id())
        )
                .andExpect(status().is(204));
        mockMvc.perform(
                        put("/demo/orders/{id}", order.id())
                )
                .andExpect(status().is(404));

        Assertions.assertEquals(10, productRepository.findById(product.id()).orElseThrow().getStockQuantity());

    }

    @Test
    void shouldUnsuccessPlaceOrdersWhenStockInsufficientException() throws Exception {
        User user = createDummyUser();
        Product product1 = productService.createProduct(new Product(
                null,
                "some-product-name",
                "100000000",
                "some-category",
                new BigDecimal("100"),
                10,
                LocalDateTime.now(),
                null
        ));
        Product product2 = productService.createProduct(new Product(
                null,
                "some-product-name",
                "100000001",
                "some-category",
                new BigDecimal("100"),
                1,
                LocalDateTime.now(),
                null
        ));

        OrderRequestDto order1 = new OrderRequestDto(
                user.id(),
                List.of(new OrderItemRequestDto(
                        product1.id(),
                        2
                ))
        );
        OrderRequestDto order2 = new OrderRequestDto(
                user.id(),
                List.of(new OrderItemRequestDto(
                        product2.id(),
                        2
                ))
        );

        List<OrderRequestDto> listOrders = List.of(order1, order2);

        var listOrderJson = objectMapper.writeValueAsString(listOrders);

        mockMvc.perform(
                post("/demo/orders/placement")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(listOrderJson)
        )
                .andExpect(status().is(409));

        Assertions.assertEquals(10, productRepository.findById(product1.id()).orElseThrow().getStockQuantity());
        Assertions.assertEquals(1, productRepository.findById(product2.id()).orElseThrow().getStockQuantity());

    }

    @AfterEach
    void cleanup(){
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        userRepository.deleteAll();
        productRepository.deleteAll();
    }

    private User createDummyUser() {
        return userService.createUser(new UserRequestDto(
                "some-name",
                32
        ));
    }
}