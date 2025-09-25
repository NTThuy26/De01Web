package deso01.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import deso01.config.JPAConfig;
import deso01.dao.UserDao;
import deso01.entity.User;

public class UserDaoImpl implements UserDao{
	private EntityManager em;

    public UserDaoImpl() {
        this.em = JPAConfig.getEntityManager();
    }
    @Override
    public boolean create(User user) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
	@Override
    public User findById(int id) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public void update(User user) {
        EntityManager em = JPAConfig.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(user);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    @Override
    public void delete(int id) {
        EntityManager em = JPAConfig.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            User u = em.find(User.class, id);
            if (u != null) {
                tx.begin();
                em.remove(u);
                tx.commit();
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<User> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u ORDER BY u.id ASC";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public long count() {
        em.clear();
        String jpql = "SELECT COUNT(u) FROM User u";
        return em.createQuery(jpql, Long.class).getSingleResult();
    }
    
    @Override
    public User login(String email, String password) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.email = :email AND u.passwd = :password";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("email", email);
            query.setParameter("password", password);

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

//    public void updateLastLogin(User user) {
//    	EntityManager em = JPAConfig.getEntityManager();
//        try {
//            em.getTransaction().begin();
//            user.setLast_login(new java.util.Date());
//            em.merge(user);
//            em.getTransaction().commit();
//        } finally {
//            em.close();
//        }
//    }
}
