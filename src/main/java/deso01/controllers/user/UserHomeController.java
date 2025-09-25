package deso01.controllers.user;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import deso01.entity.User;
import deso01.service.UserService;
import deso01.service.impl.UserServiceImpl;

@WebServlet("/user/home")
public class UserHomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null) {
            currentUser = userService.findById(1);
        } else {
            currentUser = userService.findById(currentUser.getId());
        }

        req.setAttribute("user", currentUser);
        RequestDispatcher rd = req.getRequestDispatcher("/views/user/home.jsp");
        rd.forward(req, resp);
    }
}
