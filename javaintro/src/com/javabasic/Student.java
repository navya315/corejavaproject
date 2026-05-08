package com.javabasic;

public class Student {
	int id;
	String name;
	int marks;
	void assignValues()
	{
       id=123;
       name="navya";
       marks=465;
	}
   void printdata() {
	   assignValues();
	   System.out.println("Name:"+name);
	   System.out.println("id:"+id);
	   System.out.println("marks:"+marks);
   }
   public static void main() {
	  Student s=new Student();
	  s.printdata();
	  
   }
}