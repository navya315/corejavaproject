package com.LogicalStatements;

import java.util.Scanner;

public class FoodOrder {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
        System.out.println("-------MENU --------");
		System.out.println(" Pizza");
		System.out.println(" Burger");
		System.out.println(" Drinks");
		System.out.println("-------------------");
		System.out.print("Enter your choice: ");

		String menu = sc.nextLine();

		switch (menu) {

		case "Pizza":

			System.out.println("----- Pizza Menu -----");
			System.out.println(" Corn Pizza");
			System.out.println(" Paneer Pizza");
			System.out.println(" Veg Pizza");
			System.out.println(" Chicken Pizza");
			System.out.println("----------------------");
			System.out.print("Enter your choice: ");

			String choice = sc.nextLine();

			switch (choice) {

			case "Corn Pizza":
				System.out.println("You selected Corn Pizza = 100 RS");
				break;

			case "Paneer Pizza":
				System.out.println("You selected Paneer Pizza = 200 RS");
				break;

			case "Veg Pizza":
				System.out.println("You selected Veg Pizza = 150 RS");
				break;

			case "Chicken Pizza":
				System.out.println("You selected Chicken Pizza = 300 RS");
				break;

			default:
				System.out.println("Invalid Pizza Choice");
			}
			break;

		case "Burger":

			System.out.println("----- Burger Menu -----");
			System.out.println("Veg Burger");
			System.out.println("Chicken Burger");
			System.out.println("-----------------------");
			System.out.print("Enter your choice: ");

			String sub = sc.nextLine();

			switch (sub) {

			case "Veg Burger":
				System.out.println("You selected Veg Burger = 100 RS");
				break;

			case "Chicken Burger":
				System.out.println("You selected Chicken Burger = 200 RS");
				break;

			default:
				System.out.println("Invalid Burger Choice");
			}
			break;

		case "Drinks":

			System.out.println("----- Drinks Menu -----");
			System.out.println(" Sprite");
			System.out.println(" Thumbsup");
			System.out.println("-----------------------");
			System.out.print("Enter your choice: ");

			String d = sc.nextLine();

			switch (d.toLowerCase()) {

			case "Sprite":
				System.out.println("You selected Sprite = 20 RS");
				break;

			case "Thumbsup":
				System.out.println("You selected Thumbsup = 20 RS");
				break;

			default:
				System.out.println("Invalid Drink Choice");
			}
			break;

		default:
			System.out.println("Invalid Main Menu Choice");
		}

		sc.close();
	}
}