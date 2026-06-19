package week4;
class Course {

	private String title;
	private int duration;
	private String instructor;

	Course(String title, int duration, String instructor) {
		this.title = title;
		this.duration = duration;
		this.instructor = instructor;
	}

	String getTitle() {
		return title;
	}

	int getDuration() {
		return duration;
	}

	String getInstructor() {
		return instructor;
	}

	void getCourseInfo() {
		System.out.println("Title: " + title);
		System.out.println("Duration: " + duration + " hours");
		System.out.println("Instructor: " + instructor);
	}
}

class LiveCourse extends Course {

	private String scheduleTime;

	LiveCourse(String title, int duration, String instructor, String scheduleTime) {
		super(title, duration, instructor);
		this.scheduleTime = scheduleTime;
	}

	String getScheduleTime() {
		return scheduleTime;
	}

	@Override
	void getCourseInfo() {
		System.out.println("Title: " + getTitle());
		System.out.println("Duration: " + getDuration() + " hours");
		System.out.println("Instructor: " + getInstructor());
		System.out.println("Schedule: " + scheduleTime);
	}
}

class RecordedCourse extends Course {

	private int videoCount;

	RecordedCourse(String title, int duration, String instructor, int videoCount) {
		super(title, duration, instructor);
		this.videoCount = videoCount;
	}

	int getVideoCount() {
		return videoCount;
	}

	@Override
	void getCourseInfo() {
		System.out.println("Title: " + getTitle());
		System.out.println("Duration: " + getDuration() + " hours");
		System.out.println("Instructor: " + getInstructor());
		System.out.println("Total Videos: " + videoCount);
	}
}

public class CoursePortal {

	public static void main(String[] args) {

		LiveCourse lc = new LiveCourse("Java Programming", 40, "Mr. Ali", "Mon/Wed 6PM");
		RecordedCourse rc = new RecordedCourse("Web Development", 60, "Ms. Sara", 35);

		System.out.println("--- Live Course ---");
		lc.getCourseInfo();

		System.out.println();

		System.out.println("--- Recorded Course ---");
		rc.getCourseInfo();
	}
}