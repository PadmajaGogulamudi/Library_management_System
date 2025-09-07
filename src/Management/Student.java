package Management;

import java.util.Scanner;

public class Student extends User {

	public Student(int uId, String uName, String email) {
		super(uId, uName, email);
	}

	@Override
	public void showMenu(Library library, Scanner sc) {
		while (true) {
			System.out.println("\n======= Student Menu =======");
			System.out.print("1.Borrow Book\n2.Return Book\n3.Show Available Books\n4.exit\nchoose : ");
			int n = sc.nextInt();
			sc.nextLine();
			switch (n) {
			case 1 -> {
				System.out.println("Available books are : ");
				library.getBooksList();
				System.out.print("enter book Id to borrow : ");
				int bookId=sc.nextInt();
				library.borrowBook(bookId);

			}
			case 2->{
				System.out.print("enter book id to return : ");
				int bookId=sc.nextInt();
				library.returnBook(bookId);
			}
			case 3->{
				System.out.println("Available Books : ");
				library.getBooksList();
			}
			case 4->{
				System.out.println("exiting!!");
				return;
			}
			default->{
				System.out.println("invalid selection,Try again!!");
				continue;
			}

			}
		}

	}

	

}
