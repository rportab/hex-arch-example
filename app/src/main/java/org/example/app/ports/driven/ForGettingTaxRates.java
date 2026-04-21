package org.example.app.ports.driven;

import java.math.BigDecimal;

public interface ForGettingTaxRates {
    BigDecimal taxRate(BigDecimal amount);
}
