package org.example.adapters.driving;

import lombok.RequiredArgsConstructor;
import org.example.app.ports.driving.ForCalculatingTaxes;

import java.math.BigDecimal;
import java.util.Scanner;

@RequiredArgsConstructor
public class TaxConsoleView {
    private final ForCalculatingTaxes calculator;

    public void run()
    {
        final BigDecimal amount;
        final BigDecimal tax;

        try (final Scanner scanner = new Scanner(System.in)) {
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
