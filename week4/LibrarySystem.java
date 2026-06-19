package week4;
class LibraryItem {

	String title;
	String author;
	int id;

	LibraryItem(String title, String author, int id) {
		this.title = title;
		this.author = author;
		this.id = id;
	}

	void getInfo() {
		System.out.println("ID: " + id);
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
	}
}

class Book extends LibraryItem {

	int totalPages;

	Book(String title, String author, int id, int totalPages) {
		super(title, author, id);
		this.totalPages = totalPages;
	}

	@Override
	void getInfo() {
		System.out.println("ID: " + id);
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
		System.out.println("Pages: " + totalPages);
	}
}

class Magazine extends LibraryItem {

	String frequency;

	Magazine(String title, String author, int id, String frequency) {
		super(title, author, id);
		this.frequency = frequency;
	}

	@Override
	void getInfo() {
		System.out.println("ID: " + id);
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
		System.out.println("Publication Frequency: " + frequency);
	}
}

class Newspaper extends LibraryItem {

	int issueNumber;

	Newspaper(String title, String author, int id, int issueNumber) {
		super(title, author, id);
		this.issueNumber = issueNumber;
	}

	@Override
	void getInfo() {
		System.out.println("ID: " + id);
		System.out.println("Title: " + title);
		System.out.println("Author: " + author);
		System.out.println("Issue Number: " + issueNumber);
	}
}

public class LibrarySystem {

	public static void main(String[] args) {

		LibraryItem[] catalog = {
			new Book("Harry Potter", "J.K. Rowling", 1, 500),
			new Magazine("National Geographic", "Various", 2, "Monthly"),
			new Newspaper("The Daily News", "Staff Writers", 3, 4521)
		};

		for (LibraryItem item : catalog) {
			item.getInfo();
			System.out.println();
		}
	}
}
