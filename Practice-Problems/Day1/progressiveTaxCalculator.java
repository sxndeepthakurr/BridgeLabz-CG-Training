import java.util.*;
import java.util.Scanner;

public class progressiveTaxCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double income = 1400000.00;

        double baseTax = 0;

        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }

        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }

        double cess = baseTax * 0.04;

        double totalTax = baseTax + cess;

        double netIncome = income - totalTax;

        System.out.println("Base Tax :"+baseTax);
        System.out.println("Cess :"+ cess);
        System.out.println("Total Tax :"+ totalTax);
        System.out.println("Net Take-Home :"+ netIncome);

        sc.close();
    }
}
