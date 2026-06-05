package BookStore.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import BookStore.Beans.BookPrice;

@Repository
public class PriceDAOImpl implements PricingDAO{

	
	@Autowired
	public JdbcTemplate jdbcTemplate;
	
	@Override
	public int addBookPrice(int bookid, double price) {
		try {
			String sql = "insert into bookprice(bookid, amount) values(?, ?)";
			return jdbcTemplate.update(sql, new Object[] {bookid, price});
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}

	@Override
	public int updateBookPrice(BookPrice price) {
		try {
			String sql = "UPDATE bookprice SET amount = ? WHERE bookid = ?";
			return jdbcTemplate.update(sql, price.getPrice(), price.getBookid());
		}catch(Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error:",(e));
		}
	}

	@Override
	public int deleteBookPrice(int bookid) {
		try {
			String sql = "delete from bookprice where bookid = ?";
			return jdbcTemplate.update(sql, new Object[] {bookid});
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}

	@Override
	public double getBookPrice(int bookid) {
		try {
			String sql = "select amount from bookprice where bookid = ?";
			BookPrice price = jdbcTemplate.queryForObject(sql, new Object[] {bookid},
						new RowMapper<BookPrice> () {
							@Override
							public BookPrice mapRow(ResultSet rs, int rowNum) throws SQLException {
								BookPrice price = new BookPrice();
								price.setPrice(rs.getDouble("amount"));
								return price;
							}
						}
					);
			return price.getPrice();
		}catch(Exception e){
			throw new RuntimeException();
		}
	}

}
