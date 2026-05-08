package constructors;

public class Book {
	String bookname;
	int pages;
	double price;
	String color;

	Book() {
		bookname = "xyz";
		pages = 100;
		price = 250;
		color = "blue";
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Book b = new Book();
		System.out.println("Book Name:" + b.bookname);
		System.out.println("No of pages:" + b.pages);
		System.out.println("Book Price:" + b.price);
		System.out.println("Book color:" + b.color);

	}

}
