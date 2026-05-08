package constructors;

public class Constructors2 {
	     int age;
	     String name;
	     Constructors2 (){
	    	 age=22;
	    	 name="navya";
	    	 System.out.println("default method called");
	    	 }
	     void display() {
	    	 System.out.println("name:"+name);
	    	 System.out.println("age:"+age);
	    	 
	     }

	public static void main(String[] args) {
		System.out.println("main method started");
		Constructors2 obj1=new Constructors2();
		obj1.display();
		System.out.println("main method ended");
		
	}

}
