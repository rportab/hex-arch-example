package org.example.data;

import java.math.BigDecimal;

public interface TaxRateRepository {
    BigDecimal taxRate(BigDecimal amount);
}
