package week4;
class Vehicle {

	String plateNumber;
	double baseRate;

	Vehicle(String plateNumber, double baseRate) {
		this.plateNumber = plateNumber;
		this.baseRate = baseRate;
	}

	double calculateRental(int days) {
		return baseRate * days;
	}
}

class Car extends Vehicle {

	Car(String plateNumber, double baseRate) {
		super(plateNumber, baseRate);
	}

	@Override
	double calculateRental(int days) {
		return baseRate * days;
	}
}

class Truck extends Vehicle {

	double loadFee;

	Truck(String plateNumber, double baseRate, double loadFee) {
		super(plateNumber, baseRate);
		this.loadFee = loadFee;
	}

	@Override
	double calculateRental(int days) {
		return baseRate * days + loadFee;
	}
}

class Bike extends Vehicle {

	double fixedRate;

	Bike(String plateNumber, double baseRate, double fixedRate) {
		super(plateNumber, baseRate);
		this.fixedRate = fixedRate;
	}

	@Override
	double calculateRental(int days) {
		return fixedRate;
	}
}

public class VehicleRental {

	public static void main(String[] args) {

		Car c = new Car("ABC-1234", 1500);
		Truck t = new Truck("TRK-5678", 2500, 3000);
		Bike b = new Bike("BKE-9999", 500, 1000);

		System.out.println("Plate: " + c.plateNumber);
		System.out.println("Car rental for 5 days: " + c.calculateRental(5));

		System.out.println();

		System.out.println("Plate: " + t.plateNumber);
		System.out.println("Truck rental for 5 days: " + t.calculateRental(5));

		System.out.println();

		System.out.println("Plate: " + b.plateNumber);
		System.out.println("Bike rental for 5 days: " + b.calculateRental(5));
	}
}