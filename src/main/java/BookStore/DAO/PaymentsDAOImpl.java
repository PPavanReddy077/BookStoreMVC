package BookStore.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import BookStore.Beans.Payments;
@Repository
public class PaymentsDAOImpl implements PaymentDAO{

	
	@Autowired
	public JdbcTemplate jdbcTemplate;
	
	@Override
	public int insertPayment(Payments payment) {
	    String sql =
	        "INSERT INTO payment " +
	        "(email, bookid, gateway, razorpayorderid, razorpaypaymentid, amount, currency, paymentstatus) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

	    try {
	        return jdbcTemplate.update(
	            sql,
	            payment.getEmail(),
	            payment.getBookid(),
	            payment.getGateway(),
	            payment.getOrderId(),
	            payment.getPaymentGatewayId(),
	            payment.getAmount(),
	            payment.getCurrency(),
	            payment.getPaymentStatus()
	        );
	    } catch (Exception e) {
	        e.printStackTrace(); // keep this
	        throw new RuntimeException("Payment insert failed", e);
	    }
	}
	 @Override
	 public boolean hasUserPaid(String email, int bookid) {
		 String sql = "SELECT COUNT(*) FROM payment " +
	                     "WHERE email = ? AND bookid = ? AND paymentstatus = 'SUCCESS'";
		 try {
			 int ans = jdbcTemplate.queryForObject(sql, Integer.class, email, bookid);
			 if(ans>0)return true;
			 return false;
		 }catch(Exception e) {
			 throw new RuntimeException();
		 }
	 }

	@Override
	public List<Payments> getPaymentsByUser(String email) {
		String sql = "select * from payment where email = ?";
		try{
			List<Payments> allPaymentsByUser= jdbcTemplate.query(sql, new Object[] {email},
						 new RowMapper<Payments>(){
            		public Payments mapRow(ResultSet rs, int rowNum) throws SQLException{
            			Payments payments = new Payments();
            			payments.setEmail(rs.getString("email"));
            			payments.setBookid(rs.getInt("bookid"));
            			payments.setGateway(rs.getString("gateway"));
            			payments.setOrderId(rs.getString("razorpayorderid"));
            			payments.setPaymentGatewayId(rs.getString("razorpaypaymentid"));
            			payments.setAmount(rs.getDouble("amount"));
            			payments.setCurrency(rs.getString("currency"));
            			payments.setPaymentStatus(rs.getString("paymentstatus"));
            			payments.setPaymentTime(rs.getTimestamp("payment_time"));
            			return payments;
            		}
			});
		return allPaymentsByUser;
		}catch(Exception e) {
			throw new RuntimeException("Error:"+e);
		}
	}

	@Override
	public List<Payments> getAllPayments() {
		try{
			String sql = "select * from payment";
			return jdbcTemplate.query(sql,
						 new RowMapper<Payments>(){
            		public Payments mapRow(ResultSet rs, int rowNum) throws SQLException{
            			Payments payments = new Payments();
            			payments.setEmail(rs.getString("email"));
            			payments.setBookid(rs.getInt("bookid"));
            			payments.setGateway(rs.getString("gateway"));
            			payments.setOrderId(rs.getString("razorpayorderid"));
            			payments.setPaymentGatewayId(rs.getString("razorpaypaymentid"));
            			payments.setAmount(rs.getDouble("amount"));
            			payments.setCurrency(rs.getString("currency"));
            			payments.setPaymentStatus(rs.getString("paymentstatus"));
            			payments.setPaymentTime(rs.getTimestamp("payment_time"));
            			return payments;
            		}
			});
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}
}
