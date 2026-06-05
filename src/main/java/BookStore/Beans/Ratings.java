package BookStore.Beans;

public class Ratings {
	private int rating_id;
	private double score;
	
	public Ratings() {}
	
	public Ratings(double score) {
		this.score = score;
	}

	public int getRating_id() {
		return rating_id;
	}

	public void setRating_id(int rating_id) {
		this.rating_id = rating_id;
	}

	public double getScore() {
		return score;
	}

	public void setScore(double score) {
		this.score = score;
	}
	
	
}
