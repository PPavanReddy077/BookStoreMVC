package BookStore.Beans;

public class BookPrice {
	private int bookpriceid;
	private int bookid;
	private double price;
	
	public BookPrice() {}
	
	public BookPrice(int bookid, double price) {
		super();
		this.bookid = bookid;
		this.price = price;
	}

	public int getBookpriceid() {
		return bookpriceid;
	}

	public void setBookpriceid(int bookpriceid) {
		this.bookpriceid = bookpriceid;
	}

	public int getBookid() {
		return bookid;
	}

	public void setBookid(int bookid) {
		this.bookid = bookid;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	
}
