package BookStore.DAO;

import BookStore.Beans.User;

import java.util.List;

public interface UserDAO {
    public int isUserExists(String email);
    public int addUser(User user);
    public int updateUser(User user);
    public int deleteUser(User user);
    public List<User> getAllUsers();
    public User getUser(int id);
    public User getByEmail(String email);
}
