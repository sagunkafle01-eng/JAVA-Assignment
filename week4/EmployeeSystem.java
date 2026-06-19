package week4;
class Employee {

	private String name;
	private int id;
	private double baseSalary;

	Employee(String name, int id, double baseSalary) {
		this.name = name;
		this.id = id;
		this.baseSalary = baseSalary;
	}

	String getName() {
		return name;
	}

	int getId() {
		return id;
	}

	double getBaseSalary() {
		return baseSalary;
	}

	double calculateSalary() {
		return baseSalary;
	}
}

class Manager extends Employee {

	private double bonus;

	Manager(String name, int id, double baseSalary, double bonus) {
		super(name, id, baseSalary);
		this.bonus = bonus;
	}

	double getBonus() {
		return bonus;
	}

	@Override
	double calculateSalary() {
		return getBaseSalary() + bonus;
	}
}

class Developer extends Employee {

	private int overtimeHours;
	private double rate;

	Developer(String name, int id, double baseSalary, int overtimeHours, double rate) {
		super(name, id, baseSalary);
		this.overtimeHours = overtimeHours;
		this.rate = rate;
	}

	int getOvertimeHours() {
		return overtimeHours;
	}

	double getRate() {
		return rate;
	}

	@Override
	double calculateSalary() {
		return getBaseSalary() + overtimeHours * rate;
	}
}

public class EmployeeSystem {

	public static void main(String[] args) {

		Manager m = new Manager("Dipson", 101, 60000, 15000);
		Developer d = new Developer("Ujjwal", 102, 50000, 20, 200);

		System.out.println("Name: " + m.getName());
		System.out.println("ID: " + m.getId());
		System.out.println("Manager Salary: " + m.calculateSalary());

		System.out.println();

		System.out.println("Name: " + d.getName());
		System.out.println("ID: " + d.getId());
		System.out.println("Developer Salary: " + d.calculateSalary());
	}
}