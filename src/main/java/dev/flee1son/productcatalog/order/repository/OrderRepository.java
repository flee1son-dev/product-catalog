package dev.flee1son.productcatalog.order.repository;

import dev.flee1son.productcatalog.product.service.Product;
import dev.flee1son.productcatalog.user.repository.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    // 1
    @Query("""
    SELECT o FROM OrderEntity o
        WHERE o.orderDate >= :offDate
            AND o.user.id = :userId
            AND o.status IN :statuses
    """)
    List<OrderEntity> findRecentOrders(
            @Param("offDate") LocalDateTime cutOffDate,
            @Param("userId") Long user,
            @Param("statuses") Collection<OrderStatus> statuses
    );

    List<OrderEntity> id(Long id);

    // 2
    interface TopProduct{
        Long getProductId();
        String getProductName();
        Long getTotalQuantity();
    }

    @Query(value = """
        SELECT
            p.id AS "productId",
            p.product_name AS "productName",
            SUM(oi.quantity) AS "totalQuantity"
        FROM order_items oi
        JOIN products p ON p.id = oi.product_id
        JOIN orders o ON o.id = oi.order_id
        WHERE o.status IN ('CREATED', 'ARCHIVED')
        GROUP BY p.id, p.product_name
        ORDER BY SUM(oi.quantity) DESC, p.id ASC
        LIMIT 5
    """, nativeQuery = true)
    List<TopProduct> findTop5ByQuantity();


    // 3
    interface CategoryAmount {
        String getCategory();
        BigDecimal getAmount();
    }
    @Query("""
    SELECT 
        p.category AS category, 
        SUM(oi.unitPrice * oi.quantity) AS amount
    FROM OrderEntity o
    JOIN o.items oi
    JOIN oi.product p
    WHERE o.status IN :statuses
    GROUP BY p.category
    ORDER BY p.category
    """)
    List<CategoryAmount> findGlobalAmountByCategory(@Param("statuses")Collection<OrderStatus> statuses);


    // 4
    @Query("""
    SELECT DISTINCT o.user
    FROM OrderEntity o 
    JOIN o.items oi
    JOIN oi.product p
    WHERE p.category = :category
    """)
    List<UserEntity> findUserByProductCategory(@Param("category") String category);

    // 5
    @Transactional
    @Modifying
    @Query("""
    UPDATE OrderEntity o
    SET o.status = :status
    WHERE o.orderDate < :offDate
        AND o.status IN :statuses
    """)
    void orderArchivingAtAfterMonth(
            @Param("statuses") Collection<OrderStatus> statuses,
            @Param("status") OrderStatus status,
            @Param("offDate") LocalDateTime cutOffDate
            );

    // 6
    interface MothlyAvgCheck{
        String getMonth();
        BigDecimal getAvgCheck();
    }
    @Query(value = """
    SELECT to_char(o.order_date, 'YYYY-MM') AS month,
           round(avg(oi_sum.total), 2) as avg_check
    FROM orders o 
    JOIN (
        SELECT oi.order_id,
           SUM(oi.unit_price * oi.quantity) AS total
        FROM order_items oi
        GROUP BY oi.order_id
    ) oi_sum ON oi_sum.order_id = o.id
    WHERE o.status <> 'CANCELLED'
    GROUP BY to_char(o.order_date, 'YYYY-MM')
    ORDER BY month
    """, nativeQuery = true)
    List<MothlyAvgCheck> findCheckAvgByMonths();


    // 7
    @Query("""
    SELECT DISTINCT p
    FROM OrderEntity o
    JOIN o.items oi
    JOIN oi.product p
    WHERE p.stockQuantity < :quantity
    """)
    List<Product> findProductWhenQuantityLessThan(@Param("quantity") Integer quantity);
}
