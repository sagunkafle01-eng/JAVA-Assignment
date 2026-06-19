package week4;
class Product {

	String name;
	double price;

	Product(String name, double price) {
		this.name = name;
		this.price = price;
	}

	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
	}
}

class Electronics extends Product {

	int warrantyPeriod;

	Electronics(String name, double price, int warrantyPeriod) {
		super(name, price);
		this.warrantyPeriod = warrantyPeriod;
	}

	@Override
	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Warranty: " + warrantyPeriod + " months");
	}
}

class Clothing extends Product {

	String size;
	String material;

	Clothing(String name, double price, String size, String material) {
		super(name, price);
		this.size = size;
		this.material = material;
	}

	@Override
	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Size: " + size);
		System.out.println("Material: " + material);
	}
}

class Grocery extends Product {

	String expiryDate;

	Grocery(String name, double price, String expiryDate) {
		super(name, price);
		this.expiryDate = expiryDate;
	}

	@Override
	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Expiry Date: " + expiryDate);
	}
}

public class ProductCatalog {

	public static void main(String[] args) {

		Electronics e = new Electronics("Samsung TV", 85000, 24);
		Clothing c = new Clothing("T-Shirt", 1200, "L", "Cotton");
		Grocery g = new Grocery("Milk", 60, "2025-07-01");

		System.out.println("--- Electronics ---");
		e.displayDetails();

		System.out.println();

		System.out.println("--- Clothing ---");
		c.displayDetails();

		System.out.println();

		System.out.println("--- Grocery ---");
		g.displayDetails();
	}
}