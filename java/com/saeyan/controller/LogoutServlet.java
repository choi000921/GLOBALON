package com.saeyan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout.do")   // 링크와 동일하게
public class LogoutServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    HttpSession session = req.getSession(false);
    if (session != null) session.invalidate();

    // (선택) 한번만 보여줄 안내문구
    req.getSession(true).setAttribute("flash", "로그아웃되었습니다.");

    // ▶ index.jsp로 이동
    resp.sendRedirect(req.getContextPath() + "/index.jsp");
  }
}
