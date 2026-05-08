package com.oops1;

class Student {
	private int sid;
	private String sname;
	private long sphone;

	void setSid(int sid) {
		this.sid = sid;

	}
	int getSid() {
		return sid;
	}
	void setName(String sname) {
		this.sname=sname;
	}
	String getName(){
		return sname;
	}
	void setPhone(long sphone) {
		this.sphone=sphone;
	}
	long getPhone() {
		return sphone;
	}
}