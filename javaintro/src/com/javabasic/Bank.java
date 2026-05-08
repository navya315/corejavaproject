package com.javabasic;

public class Bank {
	String name;
	static int accountnumber=99;
	double balance;
	
	void printdata() {
	System.out.println("name:"+name);
	System.out.println("accountnumber:"+accountnumber);
	System.out.println("balance:"+balance);
	}
	
	{
	   accountnumber++;
	}
   public static void main(String[] args) {
    Bank b1=new Bank();
    b1.name="navya";
    b1.balance=1000;
    b1.printdata();
    System.out.println("************************");
    Bank b2=new Bank();
    b2.name="Sneha";
    b2.balance=10000;
    b2.printdata();
	
}
}
