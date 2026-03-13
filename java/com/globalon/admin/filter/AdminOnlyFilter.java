package com.saeyan.filter;

import com.saeyan.dto.UserVO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/admin/*")
public class AdminOnlyFilter implements Filter {
    @Override public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req  = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        UserVO u = (session != null) ? (UserVO) session.getAttribute("loginUser") : null;
        if (u == null || u.getIsadmin() != 1) {
            resp.sendError(403); // 또는 resp.sendRedirect(req.getContextPath()+"/login.do");
            return;
        }
        chain.doFilter(request, response);
    }
}
