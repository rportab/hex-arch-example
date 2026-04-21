package org.example.app.useCases;

import org.example.app.ports.driven.ForGettingTaxRates;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
public class TaxCalculatorTest {
    @InjectMocks
    private TaxCalculator sut;

    @Mock
    private ForGettingTaxRates taxRateRepositoryMock;

    @Nested
    class TaxOn
    {
        @Test
        void test()
        {
            final var amount = new BigDecimal("100");
            final var taxRate = new BigDecimal(".15");

            Mockito.when(taxRateRepositoryMock.taxRate(amount)).thenReturn(taxRate);

            final var result = sut.taxOn(amount);

            Assertions.assertEquals(amount.multiply(taxRate), result);
        }
    }
}
