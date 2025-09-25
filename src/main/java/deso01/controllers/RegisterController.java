package deso01.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;

import deso01.entity.User;
import deso01.service.UserService;
import deso01.service.impl.UserServiceImpl;

@WebServlet("/register")
public class RegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullname = req.getParameter("fullname");
        String email = req.getParameter("email");
        String passwd = req.getParameter("passwd");
        String phoneStr = req.getParameter("phone");

        try {
            int phone = Integer.parseInt(phoneStr);

            User u = new User();
            u.setFullname(fullname);
            u.setEmail(email);
            u.setPasswd(passwd);
            u.setPhone(phone);
            u.setSignup_date(new Date());
            u.setAdmin(false);

            boolean created = userService.create(u);
            if (created) {
                resp.sendRedirect(req.getContextPath() + "/login");
            } else {
                req.setAttribute("error", "Không tạo được tài khoản, thử lại!");
                req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Dữ liệu nhập không hợp lệ!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
        }
    }
}
