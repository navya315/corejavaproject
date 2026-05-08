package constructors;

public class Employee {
          int id;
          String name;
          Employee(int i,String n){
        	  id=i;
        	  name=n;
        	 System.out.println("parameterized constructor called");
          }
	public static void main(String[] args) {
		System.out.println("main method started");
		Employee obj=new Employee(101,"navya");
		
		System.out.println("name is:"+obj.name);
		System.out.println("name is:"+obj.id);
		System.out.println("main method ended");
	}

}
