package constructors;

public class Constructor1 {
	
       String brand;
       double Price;
       
       Constructor1(){
    	    brand="BMW";
    	   Price=100000;
       }
       void display() {
    	   System.out.println("Car brand is:"+brand);
    	   System.out.println("Car price is:"+Price);
    	   
       }
public static void main(String[] args) {
	         Constructor1 obj1=new Constructor1();
	         obj1.display();
}
}
