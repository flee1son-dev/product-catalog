package dev.flee1son.productcatalog.order.repository.projection;

import java.math.BigDecimal;

public interface MonthlyAvgCheck {
    String getMonth();
    BigDecimal getAvgCheck();
}
