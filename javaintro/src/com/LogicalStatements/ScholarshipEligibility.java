package com.LogicalStatements;

import java.util.Scanner;

public class ScholarshipEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks (%): ");
        double marks = sc.nextDouble();

        System.out.print("Enter your family income: ");
        double income = sc.nextDouble();

        if (marks >= 75) {
            System.out.println("Marks criteria satisfied");

            if (income <= 200000) {   
                System.out.println("Eligible for Scholarship");
            } else {
                System.out.println("Not eligible (Income too high)");
            }

        } else {
            System.out.println("Not eligible (Marks too low)");
        }

        sc.close();
    }
}