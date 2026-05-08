package com.javabasic;

public class Stu {
         int id;
         String name;
         static String collegename="Vcube"; 
         static int collegeID=222;
         
	public static void main(String[] args) {
		Stu obj =new Stu();
		 obj.id=123;
		 obj.name="navya";
		 System.out.println("Student Information");
		 System.out.println("*********************");
	     System.out.println("ID:"+obj.id);
	     System.out.println("Name:"+obj.name);
	     System.out.println("college Name:"+collegename);
	     System.out.println("college ID:"+collegeID);
         System.out.println("*************************");
         Stu obj1=new Stu();
         obj1.id=456;
         obj1.name="Sneha";
         System.out.println("*********************");
         System.out.println("ID:"+obj1.id);
         System.out.println("Name:"+obj1.name);
         System.out.println("college Name:"+collegename);
         System.out.println("college ID:"+collegeID);
         System.out.println("*************************");
	}

}
