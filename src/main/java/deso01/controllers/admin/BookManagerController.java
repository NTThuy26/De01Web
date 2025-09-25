package deso01.controllers.admin;

import java.io.IOException;
import java.util.List;

import deso01.entity.Book;
import deso01.service.BookService;
import deso01.service.impl.BookServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet({"/admin/books", "/admin/book/edit", "/admin/book/delete"})
public class BookManagerController extends HttpServlet {
    private BookService bookService = new BookServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getServletPath();
        int page = req.getParameter("page") != null ? Integer.parseInt(req.getParameter("page")) : 1;
        int pageSize = 5;

        switch (action) {
            case "/admin/books":
                List<Book> books = bookService.findAll(page, pageSize);
                long total = bookService.count();
                req.setAttribute("books", books);
                req.setAttribute("total", total);
                req.setAttribute("page", page);
                req.getRequestDispatcher("/views/admin/book-manage-list.jsp").forward(req, resp);
                break;

            case "/admin/book/edit":
                if (req.getParameter("id") != null) {
                    int bookId = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("book", bookService.findById(bookId));
                }
                req.getRequestDispatcher("/views/admin/book-edit.jsp").forward(req, resp);
                break;

            case "/admin/book/delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                bookService.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/admin/books");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        int id = req.getParameter("id") != null && !req.getParameter("id").isEmpty()
                ? Integer.parseInt(req.getParameter("id")) : 0;

        Book book = new Book();
        if (id > 0) book.setBookid(id);
        book.setTitle(req.getParameter("title"));
        book.setIsbn(req.getParameter("isbn"));
        book.setPublisher(req.getParameter("publisher"));
        book.setPublish_date(java.sql.Date.valueOf(req.getParameter("publish_date")));
        book.setQuantity(Integer.parseInt(req.getParameter("quantity")));

        if (id > 0) {
            bookService.update(book);
        } else {
            bookService.insert(book);
        }

        resp.sendRedirect(req.getContextPath() + "/admin/books");
    }
}
