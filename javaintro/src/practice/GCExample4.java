package practice;
//reassigning reference
public class GCExample4 {

	public static void main(String[] args) {
		//creating two objects
		GCExample4 obj1=new GCExample4();
		GCExample4 obj2=new GCExample4();

		// obj1 now refers to obj2
		//first object created by obj1 has no reference now it is eligible 
		//for gc
		obj1=obj2;
		//request gc
		System.gc();
	
	}

}
