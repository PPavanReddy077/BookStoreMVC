package BookStore.DAO;

import java.io.InputStream;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import BookStore.Beans.Book;

public interface BookDAO {
    int addBook(Book book);
    int updateBook(Book book);
    int deleteBook(int id);
    List<Book> getAllBooks();
    Book getBookById(int id);
    boolean isBookExists(Book book);
    public byte[] toBytes(MultipartFile pdf);
    public int getBookId(Book book);
    public byte[] getBytesById(int bookid);
}
