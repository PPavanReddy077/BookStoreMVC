package BookStore.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import BookStore.Beans.Ratings;

@Repository
public class RatingDAOImpl implements RatingDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int saveRating(int userid, int bookid, double score) {
		try {
			Object[] arr = {
					userid,
					bookid,
					score
					};
			int inserted = jdbcTemplate.update("insert into ratings(userid, bookid, score) values(?, ?, ?)", arr);
			return inserted;
		}catch(Exception e) {
				throw new RuntimeException();
		}
	}

	@Override
	public double getRating(int bookid) {
		try {
			Ratings rate = jdbcTemplate.queryForObject(
                    "SELECT AVG(score) as score FROM ratings WHERE bookid = ?",
                    new Object[]{bookid},
                    new RowMapper<Ratings>() {
                        @Override
                        public Ratings mapRow(ResultSet rs, int rowNum) throws SQLException {
                            Ratings rate = new Ratings();
                            rate.setScore(rs.getDouble("score"));
                            return rate;
                        }
                    }
            );
			return rate.getScore();
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}

}
