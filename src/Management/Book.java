package Management;

public class Book {
	private int Bid;
	private String BName;
	private String Author;
	private boolean status;
	
	public Book() {
		
	}

	public Book(int bid, String bName, String author) {
		setBid(bid);
		setBName(bName);
		setAuthor(author);

		setStatus(true);

	}

	public int getBid() {
		return Bid;
	}

	public void setBid(int bid) {
		Bid = bid;
	}

	public String getBName() {
		return BName;
	}

	public void setBName(String bName) {
		BName = bName;
	}

	public String getAuthor() {
		return Author;
	}

	public void setAuthor(String author) {
		Author = author;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String toString() {

		return Bid + " ||" + BName + "||" + Author + "||" + (status ? "Available":"Not Available");
	}

}
