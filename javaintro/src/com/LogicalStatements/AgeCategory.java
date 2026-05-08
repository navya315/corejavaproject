package com.LogicalStatements;

import java.util.Scanner;

public class AgeCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age < 5) {
            System.out.println("You are a kid");
        } 
        else if (age < 12) {
            System.out.println("You are kids");
        } 
        else if (age < 20) {
            System.out.println("You are Teen");
        } 
        else if (age < 35) {
            System.out.println("You are Young");
        } 
        else if (age < 60) {
            System.out.println("You are middle age");
        } 
        else if (age < 100 && age > 60) {
            System.out.println("You are old age");
        } 
        else {
            System.out.println("Invalid age");
        }

        sc.close();
    }
}