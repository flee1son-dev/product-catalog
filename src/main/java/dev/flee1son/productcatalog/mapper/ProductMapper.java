package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.product.repository.ProductEntity;
import dev.flee1son.productcatalog.product.service.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toDomain(ProductEntity productEntity){
        return new Product(
                productEntity.getId(),
                productEntity.getName(),
                productEntity.getSku(),
                productEntity.getCategory(),
                productEntity.getPrice(),
                productEntity.getStockQuantity(),
                productEntity.getCreatedAt(),
                productEntity.isArchived()
        );
    }

    public ProductEntity toEntity (Product product){
        return new ProductEntity(
                product.id(),
                product.name(),
                product.sku(),
                product.category(),
                product.price(),
                product.stockQuantity(),
                product.createdAt(),
                product.archived()
        );
    }
}
