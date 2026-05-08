package com.javabasic;

public class Basicsalary {
	int salary;
	double allowances=30*100;
    double pf;
    double netsalary;
    void method1()
    {
    	pf=salary*0.12;
    	netsalary=salary+allowances-pf;
    	System.out.println("Salary::"+salary);
    	System.out.println("Allowances::"+allowances);
    	System.out.println("pf::"+pf);
    	System.out.println("Net salary::"+netsalary);
    	
    }

	public static void main(String[] args) {
		Basicsalary obj =new Basicsalary();
		obj.salary=20000;
		obj.method1();
	System.out.println("****************************");
	     Basicsalary obj1=new Basicsalary();
	     obj1.salary=40000;
	     obj1.method1();

	}

}
