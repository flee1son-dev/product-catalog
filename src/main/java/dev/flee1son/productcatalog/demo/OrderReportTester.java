//package dev.flee1son.productcatalog.demo;
//
//
//import dev.flee1son.productcatalog.order.repository.OrderEntity;
//import dev.flee1son.productcatalog.order.repository.OrderRepository;
//import dev.flee1son.productcatalog.order.service.OrderReportService;
//import dev.flee1son.productcatalog.product.service.Product;
//import dev.flee1son.productcatalog.user.repository.UserEntity;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.context.annotation.Profile;
//import org.springframework.web.bind.annotation.*;
//
//import java.math.BigDecimal;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/demo/orders/report")
//@Profile("demo")
//public class OrderReportTester {
//    private final Logger log = LoggerFactory.getLogger(OrderReportTester.class);
//    private final OrderReportService reportService;
//
//    public OrderReportTester(OrderReportService reportService) {
//        this.reportService = reportService;
//    }
//
//    @GetMapping("/getRecent/{id}")
//    public List<OrderEntity> getRecentOrders(
//            @PathVariable("id") Long userId
//    ){
//        log.info("Called getRecentOrders by id={}", userId);
//        return reportService.getRecentOrders(userId);
//    }
//
//    @GetMapping("/top")
//    public List<OrderRepository.TopProduct> getTop5(){
//        log.info("Called getTop5");
//        return reportService.getTop5ByQuantity();
//    }
//
//    @GetMapping("/global")
//    public Map<String, BigDecimal> getGlobalAmountByCategory(){
//        log.info("Called getGlobalAmountByCategory");
//        return reportService.getGlobalAmountByCategory();
//    }
//
//    @GetMapping("/users")
//    public List<UserEntity> getUsersByProductCategory(
//            @RequestParam("category") String category
//    ){
//        log.info("Called getUsersByProductCategory: category={}", category);
//        return reportService.getUserByProductCategory(category);
//    }
//
//    @PutMapping("/archive")
//    public void archiveOrder(){
//        log.info("Called archiveOrder");
//        reportService.archivingOrder();
//    }
//
//    @GetMapping("/lessproducts")
//    public List<Product> getProduct(){
//        log.info("Called lessProducts");
//        return reportService.getProductByLessQuantity();
//    }
//}
