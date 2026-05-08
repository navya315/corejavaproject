package com.javabasic;

public class Salary {
	int sal=20000;
	double pf;
	int allowances=100*30;
	double netSalary;
	
	void meth1()
	{
		pf=sal*0.12;
		netSalary=sal+allowances-pf;
		System.out.println("Salary"+sal);
		System.out.println("pf"+pf);
		System.out.println("Allowances"+allowances);
		System.out.println("Net salary"+netSalary);
	}
	public static void main(String[] args) {
		Salary obj=new Salary();
		obj.meth1();

	}

}
