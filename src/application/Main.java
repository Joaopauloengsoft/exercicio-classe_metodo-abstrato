package application;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<TaxPayer> list = new ArrayList<>();

        System.out.println("Enter the number of tax payers:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("TAX PAYER #" + i + ":");
            System.out.println("Individual or Company (i/c)?");
            char ch = sc.next().charAt(0);
            if (ch != 'i' & ch != 'I' & ch != 'c' & ch != 'C') {
                System.out.println("Inconclusive...");
                System.exit(0); // Fecha o aplicativo
            }
            System.out.println("Name: ");
            String name = sc.next();
            System.out.println("Anual Income: ");
            double anualIncome = sc.nextDouble();

            if (ch == 'i' || ch == 'I'){
                System.out.println("Health expenditures: ");
                double healthExp = sc.nextDouble();
                list.add(new Individual(name, anualIncome, healthExp));
            }
            if  (ch == 'c' || ch == 'C'){
                System.out.println("Number of employees: ");
                int number = sc.nextInt();
                list.add(new Company(name, anualIncome, number));
            }
        }
        System.out.println("---TAXES PAID---");
        double sum = 0;
        for (TaxPayer p : list) {
            System.out.println(p);
            sum += p.tax();
        }
        System.out.println("TOTAL TAXES: $" + String.format("%.2f",sum));
        sc.close();
    }
}