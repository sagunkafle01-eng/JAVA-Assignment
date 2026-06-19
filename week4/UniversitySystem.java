package week4;
class Person {

	private String name;
	private int id;

	Person(String name, int id) {
		this.name = name;
		this.id = id;
	}

	String getName() {
		return name;
	}

	int getId() {
		return id;
	}

	void getRoleDetails() {
		System.out.println("Name: " + name);
		System.out.println("ID: " + id);
	}
}

class Student extends Person {

	private String program;

	Student(String name, int id, String program) {
		super(name, id);
		this.program = program;
	}

	@Override
	void getRoleDetails() {
		System.out.println("Name: " + getName());
		System.out.println("ID: " + getId());
		System.out.println("Program: " + program);
	}
}

class Teacher extends Person {

	private String subject;

	Teacher(String name, int id, String subject) {
		super(name, id);
		this.subject = subject;
	}

	@Override
	void getRoleDetails() {
		System.out.println("Name: " + getName());
		System.out.println("ID: " + getId());
		System.out.println("Subject: " + subject);
	}
}

class Admin extends Person {

	private String department;

	Admin(String name, int id, String department) {
		super(name, id);
		this.department = department;
	}

	@Override
	void getRoleDetails() {
		System.out.println("Name: " + getName());
		System.out.println("ID: " + getId());
		System.out.println("Department: " + department);
	}
}

public class UniversitySystem {

	public static void main(String[] args) {

		Student s = new Student("Ali Khan", 101, "BS Computer Science");
		Teacher t = new Teacher("Dr. Ahmed", 201, "Data Structures");
		Admin a = new Admin("Sara Malik", 301, "Admissions");

		System.out.println("--- Student ---");
		s.getRoleDetails();

		System.out.println();

		System.out.println("--- Teacher ---");
		t.getRoleDetails();

		System.out.println();

		System.out.println("--- Admin ---");
		a.getRoleDetails();
	}
}
