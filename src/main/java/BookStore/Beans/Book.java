package BookStore.Beans;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


public class Book {
    private int bookID;
    private String title;
    private String author;
    private String category;
    private byte[] pdfData;
    private String pdfName;
    private double rating;
    private double price;

    public Book() {
    }
    
    public Book(String title, String author, String category, byte[] pdfData, String pdfName) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.pdfData = pdfData;
        this.pdfName = pdfName;
    }

	public int getBookID() {
		return bookID;
	}

	public void setBookID(int bookID) {
		this.bookID = bookID;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public byte[] getPdfData() {
		return pdfData;
	}

	public void setPdfData(byte[] pdfData) {
		this.pdfData = pdfData;
	}

	public String getPdfName() {
		return pdfName;
	}

	public void setPdfName(String pdfName) {
		this.pdfName = pdfName;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
    
    
}
