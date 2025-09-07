package Management;


import java.util.Scanner;

public class Librarian extends User {
	

	public Librarian(int uId, String uName, String email) {
		super(uId, uName, email);
	}

	@Override
	public void showMenu(Library library, Scanner sc) {

		while (true) {
			System.out.println("\n======= Admin Menu =======");
			System.out.print("1.Add Book\n2.Remove Book\n3.Show Available Books\n4.exit\nchoose : ");
			int n = sc.nextInt();
			sc.nextLine();
			switch (n) {
			
			case 1 -> {
				System.out.print("Enter Book Id: ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Book Name: ");
				String name = sc.nextLine();
				System.out.print("Enter Author: ");
				String author = sc.nextLine();
				library.addBook(id, name, author);

			}
			case 2 -> {
				System.out.println("Available books : ");
				library.getBooksList();
				System.out.print("enter book id you want to remove : ");
				int bookId = sc.nextInt();
				sc.nextLine();
				library.removeBook(bookId);
			}
			case 3 -> {
				System.out.println("Available books : ");
				library.getBooksList();
			}
			case 4 -> {
				System.out.println("exiting!!!");
				return;
			}
			default -> {
				System.out.println("invalid selection,try again!!");
				continue;
			}

			}

		}

	}

}
