package com.javabasic;

public class Customer {
	protected void finalize() {
		System.out.println("Finalize called...");
	}
	
	void method1()
	{
		System.out.println("Method 1");
		Customer c2 = new Customer();	 
	}

	public static void main(String[] args) {
		Customer c1 = new Customer();
		 c1.method1();
		System.gc();

	}

}
