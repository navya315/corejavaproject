package com.operators;

public class ArithematicOperators {
	
	
	
	static int add(int a,int b) {
		int add=a+b;
		return add;
	}
	
	static int sub(int c,int d) {
		int sub=c-d;
		return sub;
	}
	
	static int multi(int a,int b) {
		int multi=a*b;
		return multi;
	}
	
	static int div(int a,int b) {
		int div=a/b;
		return div;
	}
	
	static int mod(int a,int b) {
		int mod=a%b;
		return mod;
	}
	
	

	public static void main(String[] args) {
		int a=20;
		int b=10;
		int c=40;
		int d=20;
		
		System.out.println("sum is:"+add(a,b));
		System.out.println("difference is:"+sub(a,b));
		System.out.println("product is:"+multi(a,b));
		System.out.println("quotient is:"+div(a,b));
		System.out.println("remainder is:"+mod(a,b));
		

	}

}
