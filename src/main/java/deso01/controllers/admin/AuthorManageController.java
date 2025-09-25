package deso01.controllers.admin;

import deso01.entity.Author;
import deso01.service.AuthorService;
import deso01.service.impl.AuthorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/admin/authors")
public class AuthorManageController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AuthorService authorService = new AuthorServiceImpl();
    private static final int PAGE_SIZE = 5; 

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/views/admin/author-form.jsp").forward(req, resp);
                break;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Author a = authorService.findById(id);
                req.setAttribute("author", a);
                req.getRequestDispatcher("/views/admin/author-form.jsp").forward(req, resp);
                break;
            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                authorService.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/admin/authors");
                break;
            default:
                int page = 1;
                String pageParam = req.getParameter("page");
                if (pageParam != null) {
                    try {
                        page = Integer.parseInt(pageParam);
                    } catch (NumberFormatException ignored) {}
                }

                long totalRecords = authorService.count();
                int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

                List<Author> authors = authorService.findPage(page, PAGE_SIZE);

                req.setAttribute("authors", authors);
                req.setAttribute("currentPage", page);
                req.setAttribute("totalPages", totalPages);

                req.getRequestDispatcher("/views/admin/author-list.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("author_id");
        String name = req.getParameter("author_name");
        String dobStr = req.getParameter("date_of_birth");

        Author a = new Author();
        a.setAuthor_name(name);
        if (dobStr != null && !dobStr.isEmpty()) {
            a.setDate_of_birth(Date.valueOf(dobStr));
        }

        if (idStr == null || idStr.isEmpty()) {
            authorService.create(a);
        } else {
            a.setAuthor_id(Integer.parseInt(idStr));
            authorService.update(a);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/authors");
    }
}
