package dev.flee1son.productcatalog.product.service;

import dev.flee1son.productcatalog.mapper.ProductMapper;
import dev.flee1son.productcatalog.product.repository.ProductEntity;
import dev.flee1son.productcatalog.product.repository.ProductRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

@Service
public class ProductService {
    private final ProductMapper productMapper;

    private final ProductRepository productRepository;

    public ProductService(ProductMapper productMapper, ProductRepository productRepository) {
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    @Transactional
    public Product createProduct(Product productToCreate){
        if(productRepository.existsBySku(productToCreate.sku())){
            throw new EntityExistsException("Entity by this sku already exists: sku=%s".formatted(productToCreate.sku()));
        }
        if(productToCreate.price().signum() < 0){
            throw new IllegalStateException("price cannot be a negative");
        }
        if(productToCreate.stockQuantity() < 0){
            throw new IllegalStateException("Stock quantity cannot be a negative");
        }
        var productToSave = new ProductEntity(
                null,
                productToCreate.name().toLowerCase(),
                productToCreate.sku(),
                productToCreate.category().toLowerCase(),
                productToCreate.price(),
                productToCreate.stockQuantity(),
                productToCreate.createdAt()
        );

        var savedEntity = productRepository.save(productToSave);

        return new Product(
                savedEntity.getId(),
                savedEntity.getName().toLowerCase(),
                savedEntity.getSku(),
                savedEntity.getCategory().toLowerCase(),
                savedEntity.getPrice(),
                savedEntity.getStockQuantity(),
                savedEntity.getCreatedAt()
        );
    }

    public Product findById(Long id){
        var foundProduct = productRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("No found product by id: %s".formatted(id))
                );

        return productMapper.toDomain(foundProduct);
    }

    public List<Product> searchAllProduct(){
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    public List<Product> searchProductsByCategory(String category){
        return productRepository.findByCategory(category.toLowerCase())
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    @Transactional
    public Product updateProductPrice(Long id, BigDecimal newPrice){
        if(newPrice == null || newPrice.signum() < 0){
            throw new IllegalArgumentException("Price cannot be a negative");
        }

        var updatedProduct = productRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("No found product by id: %s".formatted(id))
        );
        updatedProduct.setPrice(newPrice);
        productRepository.save(updatedProduct);

        return productMapper.toDomain(updatedProduct);
    }

    public List<Product> searchProductsByCatalogExpensiveThanAverage(String category){
        var productsByCategory = searchProductsByCategory(category.toLowerCase());
        if(productsByCategory.isEmpty()){
            return List.of();
        }

        BigDecimal sumPrice = productsByCategory.stream()
                .map(Product::price)
                .reduce(BigDecimal.ZERO ,BigDecimal::add);


        BigDecimal avgPrice = sumPrice.divide(BigDecimal.valueOf(productsByCategory.size()), MathContext.DECIMAL128);

        List<ProductEntity> resultList = productRepository.findByCategoryAndPriceGreaterThan(category, avgPrice);

        return resultList.stream().map(productMapper::toDomain).toList();
    }


}
