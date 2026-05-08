package com.javabasic;

public class Methods1 {
	
	static void show() {
		System.out.println("Student Information");
	}
	static void add(){
		int a=100;
		int b=200;
		System.out.println("a+b="+(a+b));

	}
	static void sub() {
		int a=300;
		int b=200;
		System.out.println("a-b="+(a-b));
	
	}
	static void multi() {
		int a=300;
		int b=200;
		System.out.println("a*b="+(a*b));
	
	}
	static void division() {
		int a=400;
		int b=200;
		System.out.println("a/b="+(a/b));
	
	}
	static void modulus() {
		int a=400;
		int b=200;
		System.out.println("a%b="+(a%b));
	
	}
	public static void main(String[] args) {
		System.out.println("main method.....");
		show();
		add();
		multi();
		division();
		modulus();
		
		
		System.out.println("main method...");
   
	}

}
