package constructors;

public class Pen {
	String name;
	String brand;
	double cost;
	int count;
	double totalcost;

	Pen(String n, String b, double c, int cnt) {
		name = n;
		brand = b;
		cost = c;
		count = cnt;
		totalcost = cost * count;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Pen obj = new Pen("blue", "xo", 10, 5);
		System.out.println("pen type:" + obj.name);
		System.out.println("pen brand:" + obj.brand);
		System.out.println("pen cost:" + obj.cost);
		System.out.println("pen count:" + obj.count);
		System.out.println("totalcost:" + obj.totalcost);
		System.out.println("main method ended");
	}

}
