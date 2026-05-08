package com.LogicalStatements;

import java.util.Scanner;

public abstract class MovieTickets {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Main Menu");
		System.out.println("Hollywood");
		System.out.println("Bollywood");
		System.out.println("Tollywood");
		System.out.println("Enter your choice");
		String Menu=sc.next();
		 switch(Menu) {
		 case "Hollywood":
			 System.out.println("Hollywood movies are");
			 System.out.println("Avengers");
			 System.out.println("Batman");
			 String sub=sc.next();
			 switch(sub){
			 case "Avengers":
				 System.out.println("The ticket price = 800Rs");
				 break;
			 case "Batman":
				 System.out.println("The ticket price = 1000Rs");
				 break;
				 
				 default :
					 System.out.println("No movie found");
			    }
			 break;
		 case "Bollywood":
			 System.out.println("Bollywood movies are:");
			 System.out.println(" Pathaan");
			 System.out.println("Dangal");
			 System.out.println("Select Movie");
			 String s=sc.next();
			 switch(s) {
			 case"Pathaan":
				 System.out.println("The ticket price = 800Rs");
				 break;
			 case"Dangal":
				 System.out.println("The ticket price = 500Rs");
				 break;
			 default :
				 System.out.println("No movie found");
			 }
			 break;
		 case "Tollywood":
			 System.out.println("Tollywood movies are");
			 System.out.println("Varanasi");
			 System.out.println("Peddi");
			 System.out.println("Select movie");
			 String t=sc.next();
			 switch(t) {
			 case "Varanasi":
				 System.out.println("The ticket price = 1000Rs");
				 break;
			 case "Peddi":
				 System.out.println("The ticket price = 800Rs");
				 break;
				 default:
					 System.out.println("no movie found");
			 }
			 break;
		 default:
			 System.out.println("invalid selection");
		 }
		
	}

}
