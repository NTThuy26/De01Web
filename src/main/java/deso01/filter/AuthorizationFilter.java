package deso01.filter;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import deso01.entity.User;

@WebFilter("/*")
public class AuthorizationFilter implements Filter{
	@Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        HttpSession session = req.getSession(false);

        if (uri.startsWith(req.getContextPath() + "/login") 
        		|| uri.startsWith(req.getContextPath() + "/register")
                || uri.contains("css") 
                || uri.contains("js")) {
            chain.doFilter(request, response);
            return;
        }

        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        if (uri.startsWith(req.getContextPath() + "/admin") && !user.isAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        if (uri.startsWith(req.getContextPath() + "/user") && user.isAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }

        chain.doFilter(request, response);
    }
}
