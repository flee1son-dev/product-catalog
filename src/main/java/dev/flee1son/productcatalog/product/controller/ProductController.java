package dev.flee1son.productcatalog.product.controller;

import dev.flee1son.productcatalog.mapper.ProductMapper;
import dev.flee1son.productcatalog.product.dto.ProductDto;
import dev.flee1son.productcatalog.product.dto.ProductRequestDto;
import dev.flee1son.productcatalog.product.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final ProductMapper productMapper;
    private final ProductService productService;

    public ProductController(ProductMapper productMapper, ProductService productService) {
        this.productMapper = productMapper;
        this.productService = productService;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ProductDto> createProduct(
            @Valid @RequestBody ProductRequestDto request
    ){
        log.info("Get request for create product: request={}", request);

        var response = productMapper.toDto(
                productService.createProduct(productMapper.toDomain(request))
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<ProductDto> getProductById(
            @PathVariable("id") Long id
    ){
        log.info("Get request for get product by id: id={}", id);

        return ResponseEntity.status(HttpStatus.OK).body(
                productMapper.toDto(productService.findById(id))
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<ProductDto>> getAllProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(
                productService.searchAllProduct().stream()
                        .map(productMapper::toDto)
                        .toList()
        );
    }

    @GetMapping("/category")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<ProductDto>> getProductsByCategory(
            @RequestParam String category
    ){
        log.info("Get request for get products by category: category={}", category);

        return ResponseEntity.status(HttpStatus.OK).body(
                productService.searchProductsByCategory(category).stream()
                        .map(productMapper::toDto)
                        .toList()
        );
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ProductDto> updateProductPrice(
            @PathVariable("id") Long id,
            @RequestBody BigDecimal newPrice
            ){
        log.info("Get request for update product price: id={}, new price={}", id, newPrice);
        return ResponseEntity.status(HttpStatus.OK).body(
                productMapper.toDto(productService.updateProductPrice(id, newPrice))
        );
    }

    @GetMapping("/category/avg")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<ProductDto>> getProductsByCatalogWhenExpensiveThenAverage(
            @RequestParam String category
    ){
        log.info("Get request for get products by catalog expensive then average: catalog={}", category);

        return ResponseEntity.status(HttpStatus.OK).body(
                productService.searchProductsByCatalogExpensiveThanAverage(category).stream()
                        .map(productMapper::toDto)
                        .toList()
        );
    }
}
