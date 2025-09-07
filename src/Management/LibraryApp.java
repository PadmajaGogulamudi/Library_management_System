package Management;

import java.util.Scanner;

public class LibraryApp {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		User user = null;

		Library library = new Library();
		while (true) {
			System.out.println("======= Welcome to VCube Library =======");
			System.out.print("1.Admin\n2.Student\n3.exit\nchoose : ");
			int n = sc.nextInt();
			sc.nextLine();
			switch (n) {
			case 1 -> user = new Librarian(56, "admin", "ABCD@gsdjg.cd");
			case 2 -> user = new Student(1, "Paddu", "paddu5216@gsdjg.cd");
			case 3 -> {
				System.out.println("exiting!!!");
				return;
			}
			default -> {
				System.out.println("invalid selection,try again!!");
				continue;
			}

			}
			user.showMenu(library, sc);
		}

	}

}
