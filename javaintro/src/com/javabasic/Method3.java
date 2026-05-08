package com.javabasic;

public class Method3 {
	static void add(double a,int b) {
		
		System.out.println("addition:"+(a+b));
	}
	 void sub(double a,double b) {
		 System.out.println("subtraction:"+(a-b));
	 }
	 static void multi(double a,int b) {
		 System.out.println("Multiplication:"+(a*b));
	 }
	 
	 static void divide(int a,int b) {
		 System.out.println("division:"+(a/b));
	 }
	 static void modulus(int a,int b) {
		 System.out.println("modulus:"+(a%b));
	 }

	public static void main(String[] args) {
		add(5.5,10);
		Method3 obj1=new Method3();
	    obj1.sub(15.5,5);
	    multi(16.0,5);
        divide(20,10);
        modulus(20,10);
	}

}
