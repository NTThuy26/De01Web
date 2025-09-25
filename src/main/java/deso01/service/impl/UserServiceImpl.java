package deso01.service.impl;

import java.util.List;

import deso01.dao.UserDao;
import deso01.dao.impl.UserDaoImpl;
import deso01.entity.User;
import deso01.service.UserService;

public class UserServiceImpl implements UserService{
	private UserDao userDao;

    public UserServiceImpl() {
        this.userDao = new UserDaoImpl();
    }

    @Override
    public boolean register(User user) {
        return userDao.create(user);
    }

    @Override
    public User findById(int id) {
        return userDao.findById(id);
    }

    @Override
    public void update(User user) {
        userDao.update(user);
    }

    @Override
    public long count() {
        return userDao.count();
    }

    @Override
    public User login(String email, String password) {
        return userDao.login(email, password);
    }

	@Override
	public void delete(int id) {
		userDao.delete(id);
	}

	@Override
	public List<User> findAll() {
		return userDao.findAll();
	}

	@Override
	public boolean create(User user) {
		return userDao.create(user);
	}
}
