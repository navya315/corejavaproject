package constructors;

class Student1 {
	int id;
	String name;

	Student1() {
		this(101, "Navya");
		System.out.println("Default constructor called");
	}

	Student1(int id, String name) {
		this.id = id;
		this.name = name;
		System.out.println("Parameterized constructor called");
	}

	void display() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
	}

	public static void main(String[] args) {
		Student1 s = new Student1();
		s.display();
	}
}