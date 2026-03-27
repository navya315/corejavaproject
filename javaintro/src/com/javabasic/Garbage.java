package com.javabasic;

public class Garbage 
{
	protected void finalize()
	{
		System.out.println("Finalize called...");
	}
	public static void main(String[] args) {
		Garbage c1=new Garbage ();
		Garbage c2=new Garbage ();
		
		c1=null;
		System.gc();
		//System.out.println("c1 object:"+c1);
		System.out.println("c2 object:"+c2);
		
		
		
	}

}
