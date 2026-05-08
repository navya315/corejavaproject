package constructors;

class Student {
	String name;
	int age;

	Student(String name, int age) {
		this.name = name;
		this.age = age;
	}

	void display() {
		this.show();
	}

	void show() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}

	public static void main(String[] args) {
	Student s1 = new Student("Navya", 21);
		s1.display();
	}
}