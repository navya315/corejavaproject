package com.javabasic;

public class Reassigning {
	protected void finalize() {
		System.out.println("Finalize called...");
	}

	public static void main(String[] args) {
		Reassigning c1 = new Reassigning();
		Reassigning c2 = new Reassigning();
		Reassigning c3 = new Reassigning();

		//System.out.println(c1);

		c1=c2;
		System.gc();
		System.out.println(c2);
		System.out.println(c3);
		

	}

}

