package deso01.service;

import java.util.List;

import deso01.entity.User;

public interface UserService {
	boolean register(User user);       
    User findById(int id);
    boolean create(User user);
    void update(User user);            
    void delete(int id);
	long count();
	List<User> findAll();

    User login(String email, String password); 
}
