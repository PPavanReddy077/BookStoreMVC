package BookStore.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import BookStore.Beans.Book;
import BookStore.Beans.BookPrice;
import BookStore.Beans.Payments;
import BookStore.Beans.User;

public interface BookStoreService {
    public User userLogin(String email,String password);
    public User userRegister(User user);
    public String userUpdateService(User user);
    public String deleteUserService(User user);
    public boolean isUserExistsService(User user);
    public List<User> getAllUsers();
    public User getBYEmail(String email);
    public int getID(Book book);

    //books
    public String addBookService(Book book);
    public String updateBookService(Book book);
    public String deleteBookService(int id);
    public List<Book> getAllBooksService();
    public boolean isBookExistsService(Book book);
    public Book getById(int id);
    public byte[] toBytes(MultipartFile pdf);
    public byte[] togetBook(int bookid);
    
    public String rating(User user, Book book, double score);
    public double getRating(Book book);
    
    public String addBookPrice(int bookid, double amount);
    public String updatePrice(BookPrice price);
    public String deleteBookPrice(int bookid);
    public double getBookPrice(int bookid);
    
    public String insertpayment(Payments payment);
    public boolean hasUserPaid(String email, int bookid);
    public List<Payments> getPaymentsByUser(String email);
    public List<Payments> getAllPayments();
    
}