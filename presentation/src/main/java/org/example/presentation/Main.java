package org.example.presentation;

import org.example.business.TaxCalculator;
import org.example.business.impl.TaxCalculatorImpl;
import org.example.data.TaxRateRepository;
import org.example.data.impl.FixedTaxRateRepository;

public class Main {
    public static void main(String[] args) {
        final TaxRateRepository repository = new FixedTaxRateRepository();
        final TaxCalculator calculator = new TaxCalculatorImpl(repository);
        final TaxConsoleView view = new TaxConsoleView(calculator);

        view.run();
    }
}
