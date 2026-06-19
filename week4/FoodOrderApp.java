package week4;
class FoodItem {

	private String name;
	private double price;

	FoodItem(String name, double price) {
		this.name = name;
		this.price = price;
	}

	String getName() {
		return name;
	}

	double getPrice() {
		return price;
	}

	void displayMenuItem() {
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
	}
}

class Pizza extends FoodItem {

	private String size;
	private String[] toppings;

	Pizza(String name, double price, String size, String[] toppings) {
		super(name, price);
		this.size = size;
		this.toppings = toppings;
	}

	@Override
	void displayMenuItem() {
		System.out.println("Name: " + getName());
		System.out.println("Price: " + getPrice());
		System.out.println("Size: " + size);
		System.out.print("Toppings: ");
		for (int i = 0; i < toppings.length; i++) {
			System.out.print(toppings[i]);
			if (i < toppings.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println();
	}
}

class Burger extends FoodItem {

	private boolean cheese;
	private String pattyType;

	Burger(String name, double price, boolean cheese, String pattyType) {
		super(name, price);
		this.cheese = cheese;
		this.pattyType = pattyType;
	}

	@Override
	void displayMenuItem() {
		System.out.println("Name: " + getName());
		System.out.println("Price: " + getPrice());
		System.out.println("Cheese: " + cheese);
		System.out.println("Patty Type: " + pattyType);
	}
}

class Salad extends FoodItem {

	private String[] ingredients;

	Salad(String name, double price, String[] ingredients) {
		super(name, price);
		this.ingredients = ingredients;
	}

	@Override
	void displayMenuItem() {
		System.out.println("Name: " + getName());
		System.out.println("Price: " + getPrice());
		System.out.print("Ingredients: ");
		for (int i = 0; i < ingredients.length; i++) {
			System.out.print(ingredients[i]);
			if (i < ingredients.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println();
	}
}

public class FoodOrderApp {

	public static void main(String[] args) {

		String[] pt = {"Cheese", "Olives", "Mushrooms"};
		String[] si = {"Lettuce", "Tomato", "Cucumber", "Olive Oil"};

		Pizza p = new Pizza("Margherita", 850, "Large", pt);
		Burger b = new Burger("Zinger Burger", 550, true, "Chicken");
		Salad s = new Salad("Italian Salad", 400, si);

		System.out.println("--- Pizza ---");
		p.displayMenuItem();

		System.out.println();

		System.out.println("--- Burger ---");
		b.displayMenuItem();

		System.out.println();

		System.out.println("--- Salad ---");
		s.displayMenuItem();
	}
}
