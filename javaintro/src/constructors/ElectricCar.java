package constructors;

class Vehicle {
	Vehicle(String brand) {
		System.out.println("Brand:" + brand);
	}
}
	class Car extends Vehicle {
		Car(String brand, int price) {
			super(brand);
			System.out.println("Price:" + price);
		}
	}

	public class ElectricCar extends Car {
		ElectricCar(String brand, int price, int battery) {
			super(brand, price);
			System.out.println("Battery:"+battery);
		}
	

	public static void main(String[] args) {

		ElectricCar ec = new ElectricCar("Tesla", 50000, 85);
	}

}
