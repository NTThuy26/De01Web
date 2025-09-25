package deso01.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import deso01.entity.User;
import deso01.service.UserService;
import deso01.service.impl.UserServiceImpl;

import java.io.IOException;


@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	String email = req.getParameter("email");
    	String password = req.getParameter("passwd");

    	User u = userService.login(email, password);
        if (u != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", u);

            if (u.isAdmin()) { 
                resp.sendRedirect(req.getContextPath() + "/admin/home");
            } else {
                resp.sendRedirect(req.getContextPath() + "/user/home");
            }
        } else {
            req.setAttribute("error", "Invalid login!");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }

}
