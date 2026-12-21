// 1. Annual Personal Income Tax Progressive Slab Calculator
// Scenario
// At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
// Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
// Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
// Cess: Add 4% cess on the computed base tax.
// Report: Print base tax, cess, total tax, and net take-home income.
// Problem Requirement
// Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
// Sample Input
// Annual Taxable Income: Rs 1400000.00
// Sample Output
// Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00

import java.util.*;
public class AnnualPersonalIncomeTaxProgressiveSlabCalculator {
    public static void main(String[] rajat) {

        Scanner sc = new Scanner(System.in);

        double taxable_income = sc.nextDouble();
        double original_income = taxable_income;

        double base_tax = 0.0;
        double cess = 0.0, total_tax = 0.0, net_take_home = 0.0;

        int i = 0;

        while (taxable_income > 0) {

            if (i == 0) {
                taxable_income -= Math.min(taxable_income, 300000);

            } else if (i == 1) {
                base_tax += 0.05 * Math.min(taxable_income, 400000);
                taxable_income -= Math.min(taxable_income, 400000);

            } else if (i == 2) {
                base_tax += 0.10 * Math.min(taxable_income, 500000);
                taxable_income -= Math.min(taxable_income, 500000);

            } else {
                base_tax += 0.15 * taxable_income;
                taxable_income = 0;
            }

            i++;
        }

        cess = 0.04 * base_tax;
        total_tax = base_tax + cess;
        net_take_home = original_income - total_tax;

        System.out.println("Base Tax: Rs " + String.format("%.2f", base_tax));
        System.out.println("Cess: Rs " + String.format("%.2f", cess));
        System.out.println("Total Tax: Rs " + String.format("%.2f", total_tax));
        System.out.println("Net Take-Home: Rs " + String.format("%.2f", net_take_home));
    }
}