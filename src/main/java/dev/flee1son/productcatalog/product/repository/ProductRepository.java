package dev.flee1son.productcatalog.product.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByCategory(String category);
//    List<ProductEntity> findByPriceGreaterThan(BigDecimal priceIsGreaterThan);

    List<ProductEntity> findByCategoryAndPriceGreaterThan(String category, BigDecimal price);
//    List<ProductEntity> findByNameIgnoreCase(String name);
    boolean existsBySku(String sku);
//    List<ProductEntity> findByCreatedAtAfter(LocalDateTime date);
//    @Transactional
//    long deleteByCategory(String category);
}
