package org.example.data.impl;

import org.example.data.TaxRateRepository;

import java.math.BigDecimal;

public class FixedTaxRateRepository implements TaxRateRepository {
    @Override
    public BigDecimal taxRate(BigDecimal amount) {
        return new BigDecimal(".15");
    }
}
