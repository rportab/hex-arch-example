package org.example.app.useCases;

import lombok.RequiredArgsConstructor;
import org.example.app.ports.driven.ForGettingTaxRates;
import org.example.app.ports.driving.ForCalculatingTaxes;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class TaxCalculator implements ForCalculatingTaxes {
    private final ForGettingTaxRates taxRateRepository;

    @Override
    public BigDecimal taxOn(BigDecimal amount) {
        return amount.multiply(taxRateRepository.taxRate(amount));
    }
}
