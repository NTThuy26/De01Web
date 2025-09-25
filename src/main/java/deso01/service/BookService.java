package deso01.service;

import java.util.List;

import deso01.entity.Book;

public interface BookService {
	List<Book> findAll(int page, int pageSize);
    long count();
    Book findById(int bookId);
    void insert(Book book);
    void update(Book book);
    void delete(int bookId);

    List<Book> findByAuthor(int authorId, int page, int pageSize);
    long countByAuthor(int authorId);
}
