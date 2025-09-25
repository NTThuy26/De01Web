package deso01.service.impl;

import java.util.List;

import deso01.dao.BookDao;
import deso01.dao.impl.BookDaoImpl;
import deso01.entity.Book;
import deso01.service.BookService;

public class BookServiceImpl implements BookService{
	private BookDao bookDao;

    public BookServiceImpl() {
        this.bookDao = new BookDaoImpl();
    }

    @Override
    public List<Book> findAll(int page, int pageSize) {
        return bookDao.findAll(page, pageSize);
    }

    @Override
    public long count() {
        return bookDao.count();
    }

    @Override
    public Book findById(int bookId) {
        return bookDao.findById(bookId);
    }

    @Override
    public void insert(Book book) {
        bookDao.insert(book);
    }

    @Override
    public void update(Book book) {
        bookDao.update(book);
    }

    @Override
    public void delete(int bookId) {
        bookDao.delete(bookId);
    }

    @Override
    public List<Book> findByAuthor(int authorId, int page, int pageSize) {
        return bookDao.findByAuthor(authorId, page, pageSize);
    }

    @Override
    public long countByAuthor(int authorId) {
        return bookDao.countByAuthor(authorId);
    }
}
