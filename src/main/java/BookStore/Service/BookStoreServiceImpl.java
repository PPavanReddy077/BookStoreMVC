package BookStore.Service;

import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import BookStore.Beans.Book;
import BookStore.Beans.BookPrice;
import BookStore.Beans.Payments;
import BookStore.Beans.User;
import BookStore.DAO.BookDAO;
import BookStore.DAO.PaymentDAO;
import BookStore.DAO.PricingDAO;
import BookStore.DAO.RatingDAO;
import BookStore.DAO.UserDAO;

@Service
public class BookStoreServiceImpl implements BookStoreService{

    @Autowired
    public BookDAO bookDAO;
    @Autowired
    public UserDAO userDAO;
    @Autowired
    public RatingDAO ratingDAO;
    @Autowired
    public PricingDAO pricingDAO;
    @Autowired
    public PaymentDAO paymentsDAO;
    
    
    @Override
    public User userLogin(String email, String password) {
        String set = "";
        User user = new User();
        int id = 0;
        if(userDAO.isUserExists(email)>0){
            id = userDAO.isUserExists(email);
        }if(id == 0)return null;
        user = userDAO.getUser(id);
        if(user.getPassword().equals(password)){
            return user;
        }else return null;
    }

    @Override
    public User userRegister(User user) {
        int decide = userDAO.addUser(user);
        if(decide > 0 )return user;
        else return null;
    }

    @Override
    public String userUpdateService(User user) {
        int updated = userDAO.updateUser(user);
        if(updated>0)return "success";
        return "failed";
    }

    @Override
    public String deleteUserService(User user) {
        int deleted = userDAO.deleteUser(user);
        if(deleted>0)return "success";
        return "failed";
    }

    @Override
    public boolean isUserExistsService(User user) {
        int ans = userDAO.isUserExists(user.getEmail());
        if(ans == 0)return false;
        return true;
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    @Override
    public String addBookService(Book book) {
        int inserted = bookDAO.addBook(book);
        if(inserted>0)return "added";
        return "failed";
    }

    @Override
    public String updateBookService(Book book) {
        int updated = bookDAO.updateBook(book);
        if(updated>0)return "updated";
        return "failed";
    }

    @Override
    public String deleteBookService(int id) {
        int deleted = bookDAO.deleteBook(id);
        if(deleted>0)return "deleted";
        return "failed";
    }

    @Override
    public List<Book> getAllBooksService() {
        return bookDAO.getAllBooks();
    }

    @Override
    public boolean isBookExistsService(Book book) {
        return bookDAO.isBookExists(book);
    }

    @Override
    public Book getById(int id) {
        return bookDAO.getBookById(id);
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
	public String rating(User user, Book book, double score) {
		int inserted = ratingDAO.saveRating(user.getUserID(), book.getBookID(), score);
		if(inserted > 0)return "inserted";
		return "failed";
	}

	@Override
	public double getRating(Book book) {
		return ratingDAO.getRating(book.getBookID());
	}

	@Override
	public User getBYEmail(String email) {
		User user = userDAO.getByEmail(email);
		if(user != null)return user;
		return null;
	}

	@Override
	public int getID(Book book) {
		return bookDAO.getBookId(book);
	}

	@Override
	public byte[] togetBook(int bookid) {
		return bookDAO.getBytesById(bookid);
	}

	@Override
	public String addBookPrice(int bookid, double amount) {
		int ans= pricingDAO.addBookPrice(bookid, amount);
		if(ans > 0)return "price added";
		return "failed";
	}

	@Override
	public String updatePrice(BookPrice price) {
		int ans = pricingDAO.updateBookPrice(price);
		if(ans > 0)return "price updated";
		return "failed";
	}

	@Override
	public String deleteBookPrice(int bookid) {
		int ans = pricingDAO.deleteBookPrice(bookid);
		if(ans>0)return "deleted";
		return "failed";
	}

	@Override
	public double getBookPrice(int bookid) {
		return pricingDAO.getBookPrice(bookid);
	}

	@Override
	public String insertpayment(Payments payment) {
		int ans = paymentsDAO.insertPayment(payment);
		if(ans>0)return "inserted";
		return "failed";
	}

	@Override
	public boolean hasUserPaid(String email, int bookid) {
		if(paymentsDAO.hasUserPaid(email, bookid))return true;
		return false;
	}

	@Override
	public List<Payments> getPaymentsByUser(String email) {
		return paymentsDAO.getPaymentsByUser(email);
	}

	@Override
	public List<Payments> getAllPayments() {
		return paymentsDAO.getAllPayments();
	}

}
