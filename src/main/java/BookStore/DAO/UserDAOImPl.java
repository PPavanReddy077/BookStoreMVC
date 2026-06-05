package BookStore.DAO;

import BookStore.Beans.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
@Repository
public class UserDAOImPl implements UserDAO{
    @Autowired
    public JdbcTemplate jdbcTemplate;

    @Override
    public int isUserExists(String email) {
        String sql = "SELECT userid FROM user WHERE email = ?";
        List<Integer> results = jdbcTemplate.query(sql, (rs, rowNum) -> rs.getInt("userid"), email);
        return results.isEmpty() ? 0 : results.get(0);
    }

    @Override
    public int addUser(User user) {
        try{
            Object[] arr = {
                    user.getUserName(),
                    user.getEmail(),
                    user.getPassword()
            };
            int inserted = jdbcTemplate.update("insert into user(username, email, password) values(?, ?, ?)",arr);
            return inserted;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateUser(User user) {
        try{
            Object[] arr = {
                    user.getUserName(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getRole()
            };
            int updated= jdbcTemplate.update(
                    "update user set" +
                            "username = ?," +
                            "emial = ?," +
                            "password = ?," +
                            "role = ?",
                    arr);
            return updated;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteUser(User user) {
        try{
            Object[] arr = {user.getUserID()};
            int deleted = jdbcTemplate.update("delete from user where userid = ?",arr);
            return deleted;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> allUsers;
        try {
            allUsers = jdbcTemplate.query("select userid, username, email, password, role from user",
                    new RowMapper<User>() {
                        @Override
                        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
                            User user = new User();
                            user.setUserID(rs.getInt("userid"));
                            user.setUserName(rs.getString("username"));
                            user.setEmail(rs.getString("email"));
                            user.setPassword(rs.getString("password"));
                            user.setRole(rs.getString("role"));
                            return user;
                        }
                    }
            );return allUsers;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getUser(int id) {
        String sql = "select userid, username, email, password, role from user where userid = ?";
        
        List<User> users = jdbcTemplate.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setUserID(rs.getInt("userid"));
            user.setUserName(rs.getString("username"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            return user;
        }, id);
        return users.isEmpty() ? null : users.get(0);
    }

	@Override
	public User getByEmail(String email) {
		try {
			return jdbcTemplate.queryForObject("select userid, username from user where email = ?", new Object[] {email}, 
						new RowMapper<User>() {
							@Override
							public User mapRow(ResultSet rs, int rowNum) throws SQLException{
								User user = new User();
								user.setUserID(rs.getInt("userid"));
								user.setUserName(rs.getString("username"));
								return user;
							}
						}
					);
		}catch(Exception e) {
			throw new RuntimeException();
		}
	}
}
