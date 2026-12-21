package dev.flee1son.productcatalog.order.repository.projection;

public interface TopProduct{
    Long getProductId();
    String getProductName();
    Long getTotalQuantity();
}
