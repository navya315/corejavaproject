package com.oops1;

public class TestStudent {

	public static void main(String[] args) {
		Student s=new Student();
		s.setSid(1);
		s.setName("Navya");
		s.setPhone(961848362L);
		System.out.println("Student ID:"+s.getSid());
		System.out.println("Student Name:"+s.getName());
		System.out.println("Student phone:"+s.getPhone());

	}

}
