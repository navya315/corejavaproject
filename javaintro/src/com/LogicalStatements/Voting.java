package com.LogicalStatements;

import java.util.Scanner;

public class Voting {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Age");
		int age=sc.nextInt();
		
		if(age>18) {
			System.out.println("You are eligible for voting");
			System.out.println("Go to next step");
			  System.out.println("Enter your State");
			  String state=sc.next();
			    if(state.equals("Telangana")) {
			    	System.out.println("you are eligible for voting in Telangana");
			    }
			    else if(state.equals("Andhra")) {
			    	System.out.println("you are eligible for voting in Andhra");
			    }
			    else {
			    	System.out.println("you are not from telugu states");
			    }
		}
		   
		else {
			System.out.println("You are not eligible for voting");
		}
	}

}
