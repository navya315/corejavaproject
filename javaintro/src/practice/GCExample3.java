package practice;
//nullifying reference
public class GCExample3 {

	public static void main(String[] args) {
		//create object
		GCExample3 obj=new GCExample3();
		obj=null;
		//requesting gc
		System.gc();
		System.out.println("garbage collection done");
	}

}
