package com.javabasic;

import java.util.Scanner;

public class Order
{
	static void calculateBill(int price,int quantity,double deliverycharge,int discount)
	{
		
		int totalAmount=price*quantity;
		int discountAmount=(totalAmount*discount)/100;
		int afterDiscount=totalAmount-discount;
		double totalBill=afterDiscount+deliverycharge;
		System.out.println("your bill:"+totalBill);
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Price:");
		int price=sc.nextInt();
		System.out.println("Enter quantity");
		int quantity=sc.nextInt();
		System.out.println("Enter Delivery charge:");
		double deliverycharge=sc.nextDouble();
		System.out.println("Enter Discount:");
		int discount=sc.nextInt();
		calculateBill(price,quantity,deliverycharge,discount);
		
		
	}

}
