package Management;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books = new ArrayList<>();

	public void addBook(int bid, String BName, String Author) {
		Book b = new Book(bid, BName, Author);

		books.add(b);
		System.out.println("book added : " + BName);

	}

	public void getBooksList() {
		if (books.isEmpty()) {
			System.out.println("no books are available!!");
			return;
		}
		books.forEach(System.out::println);
	}

	void removeBook(int bookId) {

		if (books.removeIf(b -> b.getBid() == bookId))
			System.out.println("Book removed with ID: " + bookId);
		else
			System.out.println("selected book is not available to remove!!!");

	}

	void borrowBook(int bookId) {

		for (Book b : books) {
			if (b.getBid() == bookId && b.isStatus()) {
				b.setStatus(false);
				System.out.println("you borrowed the book : " + b.getBName());
				return;

			}

		}
		System.out.println("the given book id is not available!!!");

	}

	void returnBook(int bookId) {
		for (Book b : books) {
			if (b.getBid() == bookId && !(b.isStatus())) {
				b.setStatus(true);
				System.out.println("you have returned the book : " + b.getBName());
				return;
			}
		}
		System.out.println("Invalid return request!!");

	}

}
