package com.javabasic;

import java.util.Scanner;

class AddExample {

    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int a = sc.nextInt();
        System.out.println("enter number:");
        int b = sc.nextInt();
        AddExample obj = new AddExample();
        int result = obj.add(a, b);
       
        System.out.println("Sum = " + result);
    }
}