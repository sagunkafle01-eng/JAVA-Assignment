package week4;
class Seat {

	private int seatNumber;

	Seat(int seatNumber) {
		this.seatNumber = seatNumber;
	}

	int getSeatNumber() {
		return seatNumber;
	}

	void bookSeat() {
		System.out.println("Seat " + seatNumber + " booked.");
	}
}

class RegularSeat extends Seat {

	RegularSeat(int seatNumber) {
		super(seatNumber);
	}

	@Override
	void bookSeat() {
		System.out.println("Regular Seat " + getSeatNumber() + " booked. Enjoy the show!");
	}
}

class PremiumSeat extends Seat {

	double price;

	PremiumSeat(int seatNumber, double price) {
		super(seatNumber);
		this.price = price;
	}

	@Override
	void bookSeat() {
		double tax = price * 0.10;
		double total = price + tax + 200;
		System.out.println("Premium Seat " + getSeatNumber() + " booked.");
		System.out.println("Snack included. Luxury tax: " + tax);
		System.out.println("Total price: " + total);
	}
}

public class TheaterBooking {

	public static void main(String[] args) {

		RegularSeat r = new RegularSeat(15);
		PremiumSeat p = new PremiumSeat(3, 1500);

		System.out.println("--- Regular Seat ---");
		r.bookSeat();

		System.out.println();

		System.out.println("--- Premium Seat ---");
		p.bookSeat();
	}
}
