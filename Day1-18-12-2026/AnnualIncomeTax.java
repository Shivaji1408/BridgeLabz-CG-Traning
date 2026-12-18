// Annual Personal Income Tax Progressive Slab Calculator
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


public class AnnualIncomeTax{
    public static double calculateTax(double income){
        if(income <= 300000){
            return 0;
        }else if(income >= 300001 && income <= 700000){
            return (income * 0.05);        // (income*5)/100;
        }else if(income >= 700001 && income <= 1200000){
            return (income * 0.10);
        }else{
            return (income * 0.15);
        }
    }
    public static void printData(double income, double tax, double cess){
        System.out.println("Income : " + income);
        System.out.println("Income Tax : " + tax);
        System.out.println("Health and Education Cess : " + cess);
        System.out.println("Total Tax : " + (tax + cess));
        System.out.println("Take Home Income : " + (income - tax - cess));
    }
    public static double calculateCess(double tax){
        return tax * 0.04;
    }
    public static void main(String args[]){
        double income = 1400000;
        double tax = calculateTax(income);
        double cess = calculateCess(tax);
        printData(income, tax, cess);
    }
}