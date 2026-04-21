package org.example.adapters.driven;

import org.example.app.ports.driven.ForGettingTaxRates;

import java.math.BigDecimal;

public class FixedTaxRateRepository implements ForGettingTaxRates {
    @Override
    public BigDecimal taxRate(BigDecimal amount) {
        return new BigDecimal(".15");
    }
}
