package week4;
class Patient {

	private String name;
	private int age;

	Patient(String name, int age) {
		this.name = name;
		this.age = age;
	}

	String getName() {
		return name;
	}

	int getAge() {
		return age;
	}

	void getTreatmentPlan() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}

class InPatient extends Patient {

	private int roomNumber;

	InPatient(String name, int age, int roomNumber) {
		super(name, age);
		this.roomNumber = roomNumber;
	}

	int getRoomNumber() {
		return roomNumber;
	}

	@Override
	void getTreatmentPlan() {
		System.out.println("Name: " + getName());
		System.out.println("Age: " + getAge());
		System.out.println("Room Number: " + roomNumber);
		System.out.println("Plan: Full admission, daily checkups, medication provided.");
	}
}

class OutPatient extends Patient {

	private String appointmentDate;

	OutPatient(String name, int age, String appointmentDate) {
		super(name, age);
		this.appointmentDate = appointmentDate;
	}

	String getAppointmentDate() {
		return appointmentDate;
	}

	@Override
	void getTreatmentPlan() {
		System.out.println("Name: " + getName());
		System.out.println("Age: " + getAge());
		System.out.println("Appointment Date: " + appointmentDate);
		System.out.println("Plan: Visit on appointment date, collect prescription.");
	}
}

public class HospitalRecords {

	public static void main(String[] args) {

		InPatient ip = new InPatient("Khadga Prasad Oli", 84, 302);
		OutPatient op = new OutPatient("Sher Bahadur Deuba", 69, "2025-07-15");

		System.out.println("--- In Patient ---");
		ip.getTreatmentPlan();

		System.out.println();

		System.out.println("--- Out Patient ---");
		op.getTreatmentPlan();
	}
}
