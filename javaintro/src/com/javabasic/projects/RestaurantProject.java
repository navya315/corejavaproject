package com.javabasic.projects;

import java.util.Scanner;

public class RestaurantProject {

	static double totalbill = 0;
	static int quantity = 0;
	static int Main;
	static int Sub;
	static String type;
	static String DoyouwantContinue;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		do {

			System.out.println("Welcome to Navya's Restaurant");
			System.out.println("************************************");
			System.out.println("-------Main Menu--------");
			System.out.println("1.Starters");
			System.out.println("2.Biriyani");
			System.out.println("3.Soft Drinks");
			System.out.println("4.Desserts");
			System.out.println("--------------------------");

			Main = sc.nextInt();

			switch (Main) {
				
			case 1:

				System.out.println("Welcome to Starters Section");
				System.out.println("Select Veg or Non-Veg");
				type = sc.next();

				switch (type) {

				case "Veg":

					System.out.println("1.Crispy Corn = 150Rs");
					System.out.println("2.Veg Pakodi = 150Rs");

					Sub = sc.nextInt();

					switch (Sub) {

					case 1:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 150 * quantity;
						System.out.println("Crispy Corn Selected");
						break;

					case 2:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 150 * quantity;
						System.out.println("Veg Pakodi Selected");
						break;

					default:
						System.out.println("Invalid Choice");
					}
					break;

				case "Non-Veg":

					System.out.println("1.Chicken65 = 350Rs");
					System.out.println("2.Chilli Chicken = 350Rs");

					Sub = sc.nextInt();

					switch (Sub) {

					case 1:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 350 * quantity;
						System.out.println("Chicken65 Selected");
						break;

					case 2:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 350 * quantity;
						System.out.println("Chilli Chicken Selected");
						break;

					default:
						System.out.println("Invalid Choice");
					}
					break;

				default:
					System.out.println("Invalid Type");
				}
				break;

			
			case 2:

				System.out.println("Welcome to Biriyani Section");
				System.out.println("Enter Veg or Non-Veg");
				type = sc.next();

				switch (type) {

				case "Veg":

					System.out.println("1.Veg Biriyani = 280RS");
					System.out.println("2.Paneer Biriyani = 300RS");
					System.out.println("3.Mushroom Biriyani = 300RS");

					Sub = sc.nextInt();

					switch (Sub) {

					case 1:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 280 * quantity;
						System.out.println("Veg Biriyani Selected");
						break;

					case 2:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 300 * quantity;
						System.out.println("Paneer Biriyani Selected");
						break;

					case 3:
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 300 * quantity;
						System.out.println("Mushroom Biriyani Selected");
						break;

					default:
						System.out.println("Invalid Choice");
					}
					break;

				case "Non-Veg":

					System.out.println("1.Chicken Biriyani = 320RS");
					System.out.println("2.Mutton Biriyani = 400RS");
					System.out.println("3.Fish Biriyani = 300RS");

					Sub = sc.nextInt();

					switch (Sub) {

					case 1:
						System.out.println("Chicken Biriyani Selected");
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 320 * quantity;
						break;

					case 2:
						System.out.println("Mutton Biriyani Selected");
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 400 * quantity;
						break;

					case 3:
						System.out.println("Fish Biriyani Selected");
						System.out.println("Enter Quantity");
						quantity = sc.nextInt();
						totalbill += 300 * quantity;
						break;

					default:
						System.out.println("Invalid Choice");
					}
					break;

				default:
					System.out.println("Invalid Type");
				}
				break;

			
			case 3:

				System.out.println("Welcome to Soft Drinks Section");

				System.out.println("1.Sprite = 20RS");
				System.out.println("2.Pepsi = 20RS");
				System.out.println("3.Mountain Dew = 20RS");

				Sub = sc.nextInt();

				switch (Sub) {

				case 1:
					System.out.println("Sprite Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 20 * quantity;
					break;

				case 2:
					System.out.println("Pepsi Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 20 * quantity;
					break;

				case 3:
					System.out.println("Mountain Dew Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 20 * quantity;
					break;

				default:
					System.out.println("Invalid Choice");
				}
				break;

			
			case 4:

				System.out.println("Welcome to Desserts Section");

				System.out.println("1.Ice-Cream = 80RS");
				System.out.println("2.Gulab Jamun = 60RS");
				System.out.println("3.Fruit Salad = 100RS");

				Sub = sc.nextInt();

				switch (Sub) {

				case 1:
					System.out.println("Ice-Cream Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 80 * quantity;
					break;

				case 2:
					System.out.println("Gulab Jamun Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 60 * quantity;
					break;

				case 3:
					System.out.println("Fruit Salad Selected");
					System.out.println("Enter Quantity");
					quantity = sc.nextInt();
					totalbill += 100 * quantity;
					break;

				default:
					System.out.println("Invalid Choice");
				}
				break;

			default:
				System.out.println("Invalid Main Menu Choice");
			}

			System.out.println("Do you want to continue? Yes or No");
			DoyouwantContinue = sc.next();

		} while (DoyouwantContinue.equals("Yes"));

		System.out.println("Total Bill = " + totalbill);
		System.out.println("Thank You Visit Again");

		sc.close();
	}
}