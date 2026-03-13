package com.saeyan.controller;

import com.saeyan.dao.UserDAO;
import com.saeyan.dto.UserVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login.do")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("loginForm.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String userId = req.getParameter("user_id");
        String userPw = req.getParameter("user_pw");

        if (userId == null || userPw == null || userId.isBlank() || userPw.isBlank()) {
            req.setAttribute("error", "아이디와 비밀번호를 입력하세요.");
            req.getRequestDispatcher("loginForm.jsp").forward(req, resp);
            return;
        }

        UserDAO dao = UserDAO.getInstance();
        UserVO user = dao.login(userId, userPw); // 해시 쓰면 hashed로 변경

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("loginUser", user);
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        } else {
            req.setAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
            req.getRequestDispatcher("loginForm.jsp").forward(req, resp);
        }
    }
}
