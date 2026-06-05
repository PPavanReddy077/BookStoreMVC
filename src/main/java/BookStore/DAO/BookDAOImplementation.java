package BookStore.DAO;

import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import BookStore.Beans.Book;
@Repository
public class BookDAOImplementation implements BookDAO{
    @Autowired
    public JdbcTemplate jdbcTemplate;

    @Override
    public int addBook(Book book) {
        try{
            Object[] arr = {
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getPdfName(),
                    book.getPdfData()
            };
            int inserted = jdbcTemplate.update("insert into book(title, author, category, pdfName, pdfData) values(?, ?, ?, ?, ?)",arr);
            return inserted;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateBook(Book book) {
        try{
            Object[] arr = {
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getBookID()
            };
            int updated = jdbcTemplate.update("update book SET " +
                    "title = ?, " +
                    "author = ?, " +
                    "category = ? " +
                    "where bookID = ?",
                    arr
            );
            return updated;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteBook(int id) {
        try{
            int deleted = jdbcTemplate.update("delete from book where bookID = ?",id);
            return deleted;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> getAllBooks() {
        List<Book> allBooks ;
        try {
            allBooks = jdbcTemplate.query("SELECT b.bookid, b.title, b.category, b.author, b.pdfName, ba.amount, AVG(r.score) AS average_rating FROM book b "
            		+ "LEFT JOIN ratings r ON b.bookid = r.bookid LEFT JOIN bookprice ba ON b.bookid = ba.bookid "
            		+ "GROUP BY b.bookid, b.title, b.category, b.author, b.pdfName, ba.amount",
                    new RowMapper<Book>(){
                        public Book mapRow(ResultSet rs, int rowNum) throws SQLException{
                            Book book = new Book();
                            int id = Integer.parseInt(rs.getString("bookID"));
                            book.setBookID(id);
                            book.setTitle(rs.getString("title"));
                            book.setAuthor(rs.getString("author"));
                            book.setCategory(rs.getString("category"));
                            book.setPdfName(rs.getString("pdfName"));
                            book.setRating(rs.getDouble("average_rating"));
                            book.setPrice(rs.getDouble("amount"));
                            return book;
                        }
            });
            return allBooks;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Book getBookById(int id) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT bookID, title, category, author, pdfName FROM book WHERE bookID = ?",
                    new Object[]{id},
                    new RowMapper<Book>() {
                        @Override
                        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
                            Book book = new Book();
                            book.setBookID(rs.getInt("bookID"));
                            book.setTitle(rs.getString("title"));
                            book.setAuthor(rs.getString("author"));
                            book.setCategory(rs.getString("category"));
                            book.setPdfName(rs.getString("pdfName"));
                            return book;
                        }
                    }
            );
        } catch (Exception e) {
            return null; // or throw custom exception
        }
    }


    @Override
    public boolean isBookExists(Book book) {
        try{
            String sql = "SELECT COUNT(*) FROM book WHERE bookID = ?";
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, book.getBookID());
            return count != null && count > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

	@Override
	public byte[] toBytes(MultipartFile pdf) {
		if(!pdf.isEmpty()) {
			String pdfName = pdf.getOriginalFilename();
			try{
				InputStream in = pdf.getInputStream();
				byte[] pdfData = in.readAllBytes();
				return pdfData;
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	@Override
	public int getBookId(Book book) {
		String sql = "select bookid from book where title = ? AND category = ? AND author = ?";
	    try {
	        return jdbcTemplate.queryForObject(
	                sql, 
	                Integer.class, 
	                book.getTitle(), book.getCategory(), book.getAuthor()
	        );
	    } catch (EmptyResultDataAccessException e) {
	        return -1; 
	    }
	}

	@Override
	public byte[] getBytesById(int bookid) {
		String sql = "select pdfData from book where bookid = ?";
		return jdbcTemplate.queryForObject(sql, byte[].class, bookid);
	}
}
