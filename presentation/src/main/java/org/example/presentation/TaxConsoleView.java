package org.example.presentation;

import org.example.business.TaxCalculator;

import java.math.BigDecimal;
import java.util.Scanner;

public class TaxConsoleView {
    private final TaxCalculator calculator;

    public TaxConsoleView(TaxCalculator calculator) {
        this.calculator = calculator;
    }

    public void run() {
        final BigDecimal amount;
        final BigDecimal tax;
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- Tax Calculation System ---");
            System.out.print("Enter the amount to calculate tax for: ");
            amount = new BigDecimal(scanner.nextLine());
            tax = calculator.taxOn(amount);
            System.out.printf("Calculated tax for an amount of %.2f is: %.2f%n", amount, tax);
            System.out.printf("Total (Amount + Tax): %.2f%n", (amount.add(tax)));
        } catch (NumberFormatException e) {
            System.err.println("Error: Please enter a valid number.");
        }
    }
}
