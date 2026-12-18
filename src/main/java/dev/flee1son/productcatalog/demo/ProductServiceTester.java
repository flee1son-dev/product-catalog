package dev.flee1son.productcatalog.demo;

import dev.flee1son.productcatalog.product.service.Product;
import dev.flee1son.productcatalog.product.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/demo/products")
@Profile("demo")
public class ProductServiceTester{
    private static  final Logger log = LoggerFactory.getLogger(ProductServiceTester.class);

    private final ProductService productService;

    public ProductServiceTester(ProductService productService) {
        this.productService = productService;
    }

    Product testProduct1 = new Product(
            null,
            "Knife",
            "105105105",
            "Kitchen",
            new BigDecimal("100"),
            132,
            LocalDateTime.now(),
            null
    );
    Product testProduct2 = new Product(
            null,
            "Cup",
            "101101101",
            "Kitchen",
            new BigDecimal("200"),
            132,
            LocalDateTime.now(),
            null

    );
    Product testProduct3 = new Product(
            null,
            "Apple",
            "404404404",
            "Food",
            new BigDecimal("600"),
            132,
            LocalDateTime.now(),
            null
    );

    @PostMapping("/create1")
    public Product test1Create(){
        log.info("Called test create 1: product: {}", testProduct1);

        return productService.createProduct(testProduct1);
    }

    @PostMapping("/create2")
    public Product Test2Create(){
        log.info("Called test create 2: product: {}", testProduct2);

        return productService.createProduct(testProduct2);
    }

    @PostMapping("/create3")
    public Product Test3Create(){
        log.info("Called test create 3: product: {}", testProduct3);
        return productService.createProduct(testProduct3);
    }

    @PostMapping("/create")
    public Product TestCreate(
            @RequestBody Product product
    ){
        return productService.createProduct(product);
    }



    @GetMapping("/all")
    public List<Product> getAll(){
        log.info("Called test getAll: product");

        return productService.searchAllProduct();
    }

    @GetMapping("/{id}")
    public Product getById(
            @PathVariable("id") Long id
    ) {
        return productService.findById(id);
    }

    @GetMapping("/categories")
    public List<Product> getByCategory(
            @RequestParam("category") String category
    ) {
        return productService.searchProductsByCategory(category);
    }

    @GetMapping("/categories/avgprice")
    public List<Product> getByCategoryWhenPriceGreaterThen(
            @RequestParam("category") String  category
    ){
        return productService
                .searchProductsByCatalogExpensiveThanAverage(category);

    }


}
