package practice;

public class GCExample1 {

	public static void main(String[] args) {
		//creating two objects
		GCExample1 obj1=new GCExample1();
		GCExample1 obj2=new GCExample1();
		
		obj1=null;
		obj2=null;

		System.gc();//requesting jvm to run garbage collector
		
		System.out.println("garbage collection requested");

	}

}
