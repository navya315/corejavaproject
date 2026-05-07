package com.javabasic.projects;

import java.util.Scanner;

public class AtmWithdraw {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean cardisvalid = true;
        int PIN = 3362;
        double balance = 15000.00;

        System.out.println("********************************");

        if (cardisvalid) {

            System.out.println("Enter pin number");
            int n = sc.nextInt();

            if (n == PIN) {   
                System.out.println("Enter amount");
                double amount = sc.nextDouble();

                if (balance >= amount) {
                    balance = balance - amount;
                    System.out.println("Withdrawal Successful!");
                    System.out.println("Remaining Balance = " + balance);
                } else {
                    System.out.println("Insufficient balance!"); 
                }

            } else {
                System.out.println("Invalid PIN!!");
            }

        } else {
            System.out.println("Invalid card"); 
        }

        sc.close();
    }
}