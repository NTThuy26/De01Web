package deso01.dao.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import deso01.config.JPAConfig;
import deso01.dao.BookDao;
import deso01.entity.Book;

public class BookDaoImpl implements BookDao{
	@Override
    public List<Book> findAll(int page, int pageSize) {
        EntityManager em = JPAConfig.getEntityManager();
        TypedQuery<Book> query = em.createQuery(
            "SELECT DISTINCT b FROM Book b " +
            "LEFT JOIN FETCH b.authors a " +
            "LEFT JOIN FETCH b.ratings r " +
            "ORDER BY b.title", Book.class);
        query.setFirstResult((page - 1) * pageSize);
        query.setMaxResults(pageSize);
        List<Book> books = query.getResultList();
        em.close();
        return books;
    }

    @Override
    public long count() {
        EntityManager em = JPAConfig.getEntityManager();
        long total = em.createQuery("SELECT COUNT(b) FROM Book b", Long.class).getSingleResult();
        em.close();
        return total;
    }

    @Override
    public Book findById(int bookId) {
        EntityManager em = JPAConfig.getEntityManager();
        Book book = em.createQuery(
            "SELECT b FROM Book b " +
            "LEFT JOIN FETCH b.authors " +
            "LEFT JOIN FETCH b.ratings r " +
            "LEFT JOIN FETCH r.user " +
            "WHERE b.bookid = :id", Book.class)
            .setParameter("id", bookId)
            .getSingleResult();
        em.close();
        return book;
    }

    @Override
    public void insert(Book book) {
        EntityManager em = JPAConfig.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(book);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void update(Book book) {
        EntityManager em = JPAConfig.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(book);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(int bookId) {
        EntityManager em = JPAConfig.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Book book = em.find(Book.class, bookId);
            if (book != null) em.remove(book);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Book> findByAuthor(int authorId, int page, int pageSize) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            TypedQuery<Book> query = em.createQuery(
                "SELECT b FROM Book b JOIN FETCH b.authors a " +
                "LEFT JOIN FETCH b.ratings r " +
                "WHERE a.id = :authorId ORDER BY b.title", Book.class);
            query.setParameter("authorId", authorId);
            query.setFirstResult((page - 1) * pageSize);
            query.setMaxResults(pageSize);

            List<Book> books = query.getResultList();
            books.forEach(b -> b.getRatings().size());
            return new ArrayList<>(new LinkedHashSet<>(books));
        } finally {
            em.close();
        }
    }

    @Override
    public long countByAuthor(int authorId) {
        EntityManager em = JPAConfig.getEntityManager();
        Long count = em.createQuery(
            "SELECT COUNT(b) FROM Book b JOIN b.authors a WHERE a.id = :authorId",
            Long.class).setParameter("authorId", authorId).getSingleResult();
        em.close();
        return count;
    }
}
