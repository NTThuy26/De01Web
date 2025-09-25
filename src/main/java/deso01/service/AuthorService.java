package deso01.service;

import java.util.List;
import deso01.entity.Author;

public interface AuthorService {
    boolean create(Author author);
    Author findById(int id);
    void update(Author author);
    void delete(int id);
    List<Author> findAll();
    long count();
    
    List<Author> findPage(int page, int pageSize);
}
