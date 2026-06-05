package BookStore.DAO;

import java.util.List;

import BookStore.Beans.Payments;

public interface PaymentDAO {
	public int insertPayment(Payments payment);
    boolean hasUserPaid(String userEmail, int bookId);
    List<Payments> getPaymentsByUser(String userEmail);
    List<Payments> getAllPayments();
	
}
