package BookStore.Controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.multipart.MultipartFile;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import BookStore.Beans.Book;
import BookStore.Beans.Payments;
import BookStore.Beans.User;
import BookStore.Service.BookStoreService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
@SessionAttributes({"email", "role"})
public class UserController {

    @Autowired
    public BookStoreService bookStoreService;
    
    private final String RAZOR_PAY_KEY_ID = "rzp_test_SAMXYSHeHN90Wo";
   	private final String RAZOR_PAY_SECRET_KEY = "spPrwT4SIdIWfmmK5N1A2wHc";
    

    
    @RequestMapping("/login")
    public String login(@RequestParam("email")String email, @RequestParam("password")String password, Model model, HttpSession session){
        User user = bookStoreService.userLogin(email, password);        
        if(user != null) {

            model.addAttribute("email", user.getEmail()); 
            model.addAttribute("role", user.getRole());
        	      session.setAttribute("email", user.getEmail());
        	      session.setAttribute("username", user.getUserName());
        	      session.setAttribute("role", user.getRole());
        	return "home";
        }
        else {
        	model.addAttribute("error", "enter correct credentails");
        	return "login";
        }
    }
    
    @RequestMapping("/logout")
    public String logout(HttpSession session) {
    	session.invalidate();
        return "login";
    }
    
    @RequestMapping("/registerUser")
    public String registerUsers(@RequestParam("username")String userName, @RequestParam("email")String email, @RequestParam("password")String password) {
    	if(userName != null && email != null || password != null) {
    		User user = new User(userName, email, password);
    		User us = bookStoreService.userRegister(user);
    		if(us == null)return "registerUser";
    		else return "login";
    	}
    	return "registerUser";
    }
    
    @RequestMapping("/addBooks")
    public String addBook(@RequestParam("title")String title,
    		@RequestParam("author")String author,
    		@RequestParam("category")String category,
    		@RequestParam("pdfData")MultipartFile pdf,
    		@RequestParam("rating")double rating,
    		@RequestParam("amount") double amount,
    		Model model,
    		HttpSession session) {
    	if(pdf.isEmpty())return "addBook";
    	else {
    		User user = new User();
    		String email = (String)session.getAttribute("email");
    		user = bookStoreService.getBYEmail(email);
    		System.out.println(session.getAttribute("role"));
    		model.addAttribute("role", user.getRole());
    		String pdfName = pdf.getOriginalFilename();
    		byte[] data = bookStoreService.toBytes(pdf);
    		Book book = new Book(title, author, category, data, pdfName);
    		String ans = bookStoreService.addBookService(book);
    		if(ans.equalsIgnoreCase("added")) {
    			Book booK = new Book();
    			booK.setTitle(title);
    			booK.setCategory(category);
    			booK.setAuthor(author);
    			int bookID = bookStoreService.getID(booK);
    			Book bOok = bookStoreService.getById(bookID);
    			bookStoreService.addBookPrice(bookID, amount);
    			bookStoreService.rating(user, bOok, rating);
    			return "home";
    		}
    		else return "addBook";
    	}
    }
    
    @RequestMapping("/viewbooksJsp")
    public String viewbooks(Model model) {
    	List<Book> allBooks = bookStoreService.getAllBooksService();
    	model.addAttribute("allBooks", allBooks);
    	return "viewBooks";
    }
    
    @RequestMapping("/editBooks")
    public String updateBook(
    		@RequestParam("bookID")String bookid,
    		@RequestParam("title")String title,
    		@RequestParam("author")String author,
    		@RequestParam("category")String category,
    		Model model) {
    	Book book = new Book();
    	book.setTitle(title);
    	book.setAuthor(author);
    	book.setCategory(category);
    	int id = Integer.parseInt(bookid);
    	int bookIId = bookStoreService.getID(book);
    	System.out.println("book ID="+bookIId);
    	book.setBookID(id);
    	
    	String updated = bookStoreService.updateBookService(book);
    	if("updated".equalsIgnoreCase(updated)) {
    		List<Book> allBooks = bookStoreService.getAllBooksService();
    		model.addAttribute("allBooks", allBooks);
    		return "viewBooks";
    	}
    	return "updataBooks";
    }
    
    @RequestMapping("/deleteBook")
    public String deletingBook(@RequestParam("id")String id, Model model) {
    	int bookID = Integer.parseInt(id);
    	String deleted = bookStoreService.deleteBookService(bookID);
    	if(deleted.equalsIgnoreCase("deleted")) {
    		List<Book> allBooks = bookStoreService.getAllBooksService();
    		model.addAttribute("allBooks", allBooks);
    		return "viewBooks";
    	}
    	return "viewBooks";
    }
    
    @RequestMapping("/giveRating")
    public String givingRating(@RequestParam("id")int bookid, @RequestParam("rating")double rating, Model model, HttpSession session) {
    	String email = (String)session.getAttribute("email");
    	User user = bookStoreService.getBYEmail(email);
    	user.setEmail(email);
    	Book book = bookStoreService.getById(bookid);
    	String ins = bookStoreService.rating(user, book, rating);
    	if("inserted".equalsIgnoreCase(ins)) {
    		List<Book> allBooks = bookStoreService.getAllBooksService();
    		model.addAttribute("allBooks", allBooks);
    		return "viewBooks";
    	}
    	return "";
    }
    
    @RequestMapping(value = "/pdf/view/{bookId}", produces = "application/pdf")
    public void viewPdf(
            @PathVariable("bookId") int bookId,
            HttpServletResponse response,
            HttpSession session) throws IOException {

        if (session.getAttribute("email") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        byte[] pdfBytes = bookStoreService.togetBook(bookId);

        if (pdfBytes == null || pdfBytes.length == 0) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "PDF not found");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader(
            "Content-Disposition",
            "inline; filename=book_" + bookId + ".pdf"
        );
        response.setContentLength(pdfBytes.length);

        OutputStream out = response.getOutputStream();
        out.write(pdfBytes);
        out.flush();
    }    	
    
    @RequestMapping("/pay")
    public String createOrder(@RequestParam("id")int bookid, Model model) throws RazorpayException {
    	RazorpayClient rzp = new RazorpayClient(RAZOR_PAY_KEY_ID, RAZOR_PAY_SECRET_KEY);
    	double amount = bookStoreService.getBookPrice(bookid);
    	int amountPaise = (int)(amount * 100);
    	JSONObject orderRequest = new JSONObject();
    	orderRequest.put("amount", amount * 100);
    	orderRequest.put("currency", "INR");
    	orderRequest.put("receipt", "book_"+bookid);
    	Order order = rzp.orders.create(orderRequest);
    	model.addAttribute("orderId", order.get("id"));
    	model.addAttribute("amountPaise", amountPaise);
    	model.addAttribute("bookid", bookid);
    	model.addAttribute("key", RAZOR_PAY_KEY_ID);
    	return "pay";
    	}
    
    @RequestMapping("/success")
    public String verifyPayment(@RequestParam("paymentId")String paymentId, @RequestParam("orderId")String orderId,
            @RequestParam("bookid")int bookid,
            @RequestParam("amountPaise")int amountPaise,
            HttpSession session,
            Model model) {
    	Payments payment = new Payments();
    	String email = (String)session.getAttribute("email");
    	payment.setEmail(email);
    	payment.setBookid(bookid);
    	payment.setGateway("Razor Pay");
    	payment.setOrderId(orderId);
    	payment.setPaymentGatewayId(paymentId);
    	double amount = amountPaise/100.0 ;
    	payment.setAmount(amount);
    	payment.setCurrency("INR");
    	payment.setPaymentStatus("Success");
    	bookStoreService.insertpayment(payment);
    	return "redirect:/downloadpage?id="+bookid;
    }
    
    @RequestMapping("/downloadpage")
    public String downloadPage(@RequestParam("id") int bookid, Model model) {
        model.addAttribute("bookid", bookid);
        return "downloadPage";
    }
    
    
    @RequestMapping("/download")
    public void download(@RequestParam("id")int bookid, Model model, HttpSession session, HttpServletResponse response) throws IOException {
    	String email = (String)session.getAttribute("email");
    	if (!bookStoreService.hasUserPaid(email, bookid)) {
            response.sendRedirect("viewbooks?error=payment_required");
            return;
        }
    	
    	byte[] bookPdf = bookStoreService.togetBook(bookid);
    	Book book = bookStoreService.getById(bookid);
    	
        response.setContentType("application/pdf");
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=\"" + book.getTitle() + ".pdf\""
        );System.out.println("vaddhu");
        response.setContentLength(bookPdf.length);
        response.getOutputStream().write(bookPdf);
        response.getOutputStream().flush();
    }
    
}