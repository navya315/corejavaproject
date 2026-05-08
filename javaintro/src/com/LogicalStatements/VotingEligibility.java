package com.LogicalStatements;

import java.util.Scanner;

public class VotingEligibility {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter age");
		int age = sc.nextInt();

		if (age > 18) {
			System.out.println("Congratulations!!");
			System.out.println("you are eligible for voting!!");
		}
		else { 
			System.out.println("you are not eligible for voting");
		}

	}

}
