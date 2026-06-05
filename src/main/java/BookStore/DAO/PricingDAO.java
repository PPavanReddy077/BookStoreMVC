package BookStore.DAO;

import BookStore.Beans.BookPrice;

public interface PricingDAO {
	public int addBookPrice(int bookid, double price);
	public int updateBookPrice(BookPrice price);
	public int deleteBookPrice(int bookid);
	public double getBookPrice(int bookid);
}
