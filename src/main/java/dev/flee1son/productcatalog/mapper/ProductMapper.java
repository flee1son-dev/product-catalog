package dev.flee1son.productcatalog.mapper;

import dev.flee1son.productcatalog.product.dto.ProductDto;
import dev.flee1son.productcatalog.product.dto.ProductRequestDto;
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

    public Product toDomain(ProductDto productDto){
        return new Product(
                productDto.id(),
                productDto.name(),
                productDto.sku(),
                productDto.category(),
                productDto.price(),
                productDto.stockQuantity(),
                productDto.createdAt(),
                productDto.archived()
        );
    }

    public Product toDomain(ProductRequestDto productRequestDto){
        return new Product(
                null,
                productRequestDto.name(),
                productRequestDto.sku(),
                productRequestDto.category(),
                productRequestDto.price(),
                productRequestDto.stockQuantity(),
                productRequestDto.createdAt(),
                null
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

    public ProductDto toDto(Product product){
        return new ProductDto(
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
