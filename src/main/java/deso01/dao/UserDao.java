package deso01.dao;

import java.util.List;

import deso01.entity.User;

public interface UserDao {
	User findById(int id);
	void update(User user);
	boolean create(User user);
	void delete(int id);
	long count();
	List<User> findAll();
	
	User login(String email, String password);

}
