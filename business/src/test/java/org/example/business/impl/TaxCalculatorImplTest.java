package org.example.business.impl;

import org.example.data.TaxRateRepository;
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
public class TaxCalculatorImplTest {
    @InjectMocks
    private TaxCalculatorImpl sut;

    @Mock
    private TaxRateRepository taxRateRepositoryMock;

    @Nested
    class TaxOn {
        @Test
        void test()
        {
            final var amount = BigDecimal.valueOf(100);
            final var rate = BigDecimal.valueOf(.15);

            Mockito.when(taxRateRepositoryMock.taxRate(amount)).thenReturn(rate);

            final var result = sut.taxOn(amount);

            Assertions.assertEquals(amount.multiply(rate), result);
        }
    }
}
