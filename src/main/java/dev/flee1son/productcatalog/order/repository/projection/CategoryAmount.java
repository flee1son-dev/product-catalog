package dev.flee1son.productcatalog.order.repository.projection;

import java.math.BigDecimal;

public interface CategoryAmount {
    String getCategory();
    BigDecimal getAmount();
}
