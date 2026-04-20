package org.example.business.impl;

import lombok.RequiredArgsConstructor;
import org.example.business.TaxCalculator;
import org.example.data.TaxRateRepository;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class TaxCalculatorImpl implements TaxCalculator {
    private  final TaxRateRepository taxRateRepository;

    @Override
    public BigDecimal taxOn(BigDecimal amount) {
        return amount.multiply(taxRateRepository.taxRate(amount));
    }
}
