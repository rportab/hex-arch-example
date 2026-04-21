package org.example;

import org.example.adapters.driven.FixedTaxRateRepository;
import org.example.adapters.driving.TaxConsoleView;
import org.example.app.ports.driven.ForGettingTaxRates;
import org.example.app.ports.driving.ForCalculatingTaxes;
import org.example.app.useCases.TaxCalculator;

public class Main {
    public static void main(String[] args)
    {
        final ForGettingTaxRates taxRateRepository = new FixedTaxRateRepository();
        final ForCalculatingTaxes taxCalculator = new TaxCalculator(taxRateRepository);
        final TaxConsoleView view = new TaxConsoleView(taxCalculator);

        view.run();
    }
}
