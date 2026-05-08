package com.LogicalStatements;

import java.util.Scanner;

public class Login {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter user name:");
		String s=sc.nextLine();
		
		System.out.println("Enter password:");
		int i=sc.nextInt();
		
		if(s.equals("admin")&&i==1234) {
			System.out.println("login successful");
		}
		else {
			System.out.println("invalid usename or password");
		}
		
	}

}
