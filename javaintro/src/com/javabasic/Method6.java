package com.javabasic;
import java.util.Scanner;

public class Method6 {

    static void bill(double price, int quantity, double deliverycharge, double discount) {
        double totalamount = price * quantity;
        System.out.println(totalamount);
        double discountamount = (totalamount * discount) / 100;
        System.out.println(discountamount);
        double afterdiscount = totalamount - discountamount;
        System.out.println(afterdiscount);

        double totalBill = afterdiscount + deliverycharge;
        System.out.println(deliverycharge);


        System.out.println("Your total amount: " + totalBill);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter price:");
        double price = sc.nextDouble();
        System.out.println("Enter Quantity:");
        int quantity = sc.nextInt();
        System.out.println("Enter delivery charge:");
        double deliverycharge = sc.nextDouble();
        System.out.println("Enter discount:");
        double discount = sc.nextDouble();
        bill(price, quantity, deliverycharge, discount);

        
    }
}