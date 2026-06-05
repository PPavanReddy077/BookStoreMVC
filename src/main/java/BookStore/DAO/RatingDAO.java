package BookStore.DAO;

public interface RatingDAO {
	public int saveRating(int userid, int bookid, double score);
	public double getRating(int bookid);
}
