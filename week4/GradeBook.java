package week4;
class Student {

	private String name;
	private int rollNumber;
	private double[] marks;

	Student(String name, int rollNumber, double[] marks) {
		this.name = name;
		this.rollNumber = rollNumber;
		this.marks = marks;
	}

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

	int getRollNumber() {
		return rollNumber;
	}

	void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	double[] getMarks() {
		return marks;
	}

	void setMarks(double[] marks) {
		this.marks = marks;
	}

	double calculateAverage() {
		double total = 0;
		for (int i = 0; i < marks.length; i++) {
			total += marks[i];
		}
		return total / marks.length;
	}
}

class GraduateStudent extends Student {

	private String thesisTopic;

	GraduateStudent(String name, int rollNumber, double[] marks, String thesisTopic) {
		super(name, rollNumber, marks);
		this.thesisTopic = thesisTopic;
	}

	String getThesisTopic() {
		return thesisTopic;
	}

	void setThesisTopic(String thesisTopic) {
		this.thesisTopic = thesisTopic;
	}

	void printThesisTitle() {
		System.out.println("Thesis Topic: " + thesisTopic);
	}
}

public class GradeBook {

	public static void main(String[] args) {

		double[] m1 = {78, 85, 90, 72, 88};
		Student s = new Student("MOhan", 101, m1);

		System.out.println("Name: " + s.getName());
		System.out.println("Roll Number: " + s.getRollNumber());
		System.out.println("Average Marks: " + s.calculateAverage());

		System.out.println();

		double[] m2 = {91, 87, 95, 89, 93};
		GraduateStudent gs = new GraduateStudent("Sara", 202, m2, "Machine Learning in Healthcare");

		System.out.println("Name: " + gs.getName());
		System.out.println("Roll Number: " + gs.getRollNumber());
		System.out.println("Average Marks: " + gs.calculateAverage());
		gs.printThesisTitle();
	}
}