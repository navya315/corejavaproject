package practice;

public class IdentifierExample3 {
//method is also identifier
	void DisplayMessage() {
		System.out.println("hello from method");
	}
	public static void main(String[] args) {
		IdentifierExample3 obj=new IdentifierExample3();
		obj.DisplayMessage();//calling method
	}

}
