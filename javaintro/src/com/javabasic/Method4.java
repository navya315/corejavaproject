package com.javabasic;

public class Method4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		getname("Navya");
		method1('A');
		method2('B');
		
		

	}
     static void getname(String name) {
    	 System.out.println("Good mornig Ms:"+name);
    	 
     }
     
     static void method1(char c) {
    	 System.out.println(c);
    	 
     }
     
     static void method2(int c) {
    	 System.out.println(c);
    	 
     }
}
