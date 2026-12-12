package dev.flee1son.productcatalog.web.exceptions;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(Long productId) {
        super("Insufficient stock " + productId);
    }
}
