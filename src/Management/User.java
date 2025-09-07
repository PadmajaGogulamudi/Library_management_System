package Management;

import java.util.Scanner;

public abstract class User {
	protected int UId;
	protected String UName;
	protected String email;

	public User(int uId, String uName, String email) {
		this.UId = uId;
		this.UName = uName;
		this.email = email;
	}

	abstract public void showMenu(Library library, Scanner sc);
}
