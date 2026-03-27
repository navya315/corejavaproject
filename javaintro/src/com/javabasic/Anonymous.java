package com.javabasic;

public class Anonymous {
	protected void finalize() {
	System.out.println("Finalize called...");
}

    public static void main(String[] args) {
    Anonymous c1 = new Anonymous();
    Anonymous c2 = new Anonymous();
	
	new Anonymous();

    System.gc();
	
	

}

}


