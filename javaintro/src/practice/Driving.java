package practice;

import java.util.Scanner;

public class Driving {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		
		if(age>=18) {
			System.out.println("your age is eligible for driving liesence");
			System.out.println("Go to next step");
			System.out.println("Is your id valid");
			String id=sc.next();
			if(id.equals("yes")) {
				System.out.println("you are eligible now");
			}
			else {
				System.out.println("invalid id you are not eligible");
			}
		}
		else {
			System.out.println("you are not eligible");
		}
		
		
	}

}
