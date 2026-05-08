package com.LogicalStatements;

import java.util.Scanner;

public class Maximum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
	    System.out.println("Enter first number");
	    int a =sc.nextInt();
	    
	    System.out.println("Enter second number");
	    int b =sc.nextInt();
	    
	    System.out.println("Enter third number");
	    int c =sc.nextInt();
	    
	    if(a>b&&a>c){
	    	System.out.println("first number is maximum.");
	    }
	    if(b>c) {
	    	System.out.println("second number is maximum.");

	    }
	    else {
	    	System.out.println("third number is maximum. ");
	    }
	    
	}
	

}
