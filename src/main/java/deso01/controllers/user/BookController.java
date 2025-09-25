package deso01.controllers.user;

import java.io.IOException;
import java.util.List;

import deso01.entity.Book;
import deso01.service.BookService;
import deso01.service.impl.BookServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet({"/user/books", "/user/book/detail"})
public class BookController extends HttpServlet {
    private BookService bookService = new BookServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getServletPath();
        int page = req.getParameter("page") != null ? Integer.parseInt(req.getParameter("page")) : 1;
        int pageSize = 5;

        switch (action) {
            case "/user/books":
                List<Book> books = bookService.findAll(page, pageSize);
                long total = bookService.count();
                req.setAttribute("books", books);
                req.setAttribute("total", total);
                req.setAttribute("page", page);
                req.getRequestDispatcher("/views/user/book-list.jsp").forward(req, resp);
                break;

            case "/user/book/detail":
                int id = Integer.parseInt(req.getParameter("id"));
                Book book = bookService.findById(id);
                req.setAttribute("book", book);
                req.getRequestDispatcher("/views/user/books.jsp").forward(req, resp);
                break;
        }
    }
}
