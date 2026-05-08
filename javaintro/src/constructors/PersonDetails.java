package constructors;

public class PersonDetails {
	String name;
	int age;
	String DOB;
	String qualification;
	long phone;

	PersonDetails(String name, int age, String DOB, String qualification, long phone) {
		this.name = name;
		this.age = age;
		this.DOB = DOB;
		this.qualification = qualification;
		this.phone = phone;
	}

	public static void main(String[] args) {
		System.out.println("main method stated");
		PersonDetails obj = new PersonDetails("navya", 22, "23-1-2004", "Degree", 9618483362L);
		PersonDetails obj1 = new PersonDetails("navya", 22, "23-1-2004", "Degree", 9618483362L);
		obj.Display();
		obj1.Display();
		System.out.println("main method ended");

	}

	void Display() {
		System.out.println("Name:" + name);
		System.out.println("age:" +age);
		System.out.println("DOB:" +DOB);
		System.out.println("qualification:" +qualification);
		System.out.println("phone:" +phone);
	}
}
