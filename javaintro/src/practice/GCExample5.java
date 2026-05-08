package practice;
//anonymous object
public class GCExample5 {
	
    protected void finalize() {
    	System.out.println("Anonymous object collected");
    }
	public static void main(String[] args) {
		//creating object without reference
		//no variable is pointing--->immediately eligible for gc
		new GCExample5();
		
		//request gc
		System.gc();
		
	}

}
