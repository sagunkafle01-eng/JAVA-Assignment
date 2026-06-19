package week4;
class Ticket {

	String ticketNumber;
	double price;

	Ticket(String ticketNumber, double price) {
		this.ticketNumber = ticketNumber;
		this.price = price;
	}

	void generateTicket() {
		System.out.println("Ticket Number: " + ticketNumber);
		System.out.println("Price: " + price);
	}
}

class BusTicket extends Ticket {

	int seatNumber;

	BusTicket(String ticketNumber, double price, int seatNumber) {
		super(ticketNumber, price);
		this.seatNumber = seatNumber;
	}

	@Override
	void generateTicket() {
		System.out.println("--- Bus Ticket ---");
		System.out.println("Ticket Number: " + ticketNumber);
		System.out.println("Price: " + price);
		System.out.println("Seat Number: " + seatNumber);
	}
}

class TrainTicket extends Ticket {

	String coachType;

	TrainTicket(String ticketNumber, double price, String coachType) {
		super(ticketNumber, price);
		this.coachType = coachType;
	}

	@Override
	void generateTicket() {
		System.out.println("--- Train Ticket ---");
		System.out.println("Ticket Number: " + ticketNumber);
		System.out.println("Price: " + price);
		System.out.println("Coach Type: " + coachType);
	}
}

class FlightTicket extends Ticket {

	String boardingGate;

	FlightTicket(String ticketNumber, double price, String boardingGate) {
		super(ticketNumber, price);
		this.boardingGate = boardingGate;
	}

	@Override
	void generateTicket() {
		System.out.println("--- Flight Ticket ---");
		System.out.println("Ticket Number: " + ticketNumber);
		System.out.println("Price: " + price);
		System.out.println("Boarding Gate: " + boardingGate);
	}
}

public class TicketSystem {

	public static void main(String[] args) {

		BusTicket bt = new BusTicket("BUS-001", 150, 12);
		TrainTicket tt = new TrainTicket("TRN-202", 800, "AC Sleeper");
		FlightTicket ft = new FlightTicket("FLT-999", 5500, "Gate B7");

		bt.generateTicket();
		System.out.println();
		tt.generateTicket();
		System.out.println();
		ft.generateTicket();
	}
}