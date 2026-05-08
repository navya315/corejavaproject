package com.operators;

public class ArithematicOPerators2 {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("a value"+a);//20
		System.out.println("b value"+b);//10
		
		b=(a+b)-(a=b);//(30)-(20);
		System.out.println("a value"+a);//10
		System.out.println("b value"+b);//20
		
		
		
	}

}
