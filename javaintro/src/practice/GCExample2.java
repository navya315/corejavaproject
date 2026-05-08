package practice;
//using finalize method()
public class GCExample2 {
	
protected void finalize() {
	System.out.println("object is garbage collected");
}
public static void main(String[] args) {
	
	//creating object
	GCExample2 obj=new GCExample2();
	
	//making object null
	obj=null;
	
	//requesting gc 
	System.gc();

	}

}
