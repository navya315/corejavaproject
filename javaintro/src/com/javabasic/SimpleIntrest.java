package com.javabasic;

import java.util.Scanner;

public class SimpleIntrest {
	
	static double CalculateSI(double amount,double rate,double time) {
		double SI=(amount*rate*time)/100;
		
		return SI;
	}

	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		SimpleIntrest S=new SimpleIntrest();
		System.out.println("Enter Amount:");
		double amount=sc.nextDouble();
		System.out.println("Enter rate:");
		double rate=sc.nextDouble();
		System.out.println("Enter time:");
		double time=sc.nextDouble();
		double simple=CalculateSI(amount,rate,time);
		System.out.println("Simple Intrest is  "+simple);
		
	}

}
