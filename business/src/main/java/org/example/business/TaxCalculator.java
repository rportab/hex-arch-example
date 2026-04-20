package org.example.business;

import java.math.BigDecimal;

public interface TaxCalculator {
    BigDecimal taxOn(BigDecimal amount);
}
