package deso01.service.impl;

import java.util.List;
import deso01.dao.AuthorDao;
import deso01.dao.impl.AuthorDaoImpl;
import deso01.entity.Author;
import deso01.service.AuthorService;

public class AuthorServiceImpl implements AuthorService {
    AuthorDao dao = new AuthorDaoImpl();

    @Override
    public boolean create(Author author) {
        return dao.create(author);
    }

    @Override
    public Author findById(int id) {
        return dao.findById(id);
    }

    @Override
    public void update(Author author) {
        dao.update(author);
    }

    @Override
    public void delete(int id) {
        dao.delete(id);
    }

    @Override
    public List<Author> findAll() {
        return dao.findAll();
    }

    @Override
    public long count() {
        return dao.count();
    }
    
    @Override
    public List<Author> findPage(int page, int pageSize) {
        return dao.findPage(page, pageSize);
    }
}
