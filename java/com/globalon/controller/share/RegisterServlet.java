package com.saeyan.controller;

import com.saeyan.dao.UserDAO;
import com.saeyan.dto.UserVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

//src/main/java/com/saeyan/controller/RegisterServlet.java
@WebServlet("/register.do")
public class RegisterServlet extends HttpServlet {
 private static final String JSP_PATH = "/registerForm.jsp"; // 또는 /WEB-INF/views/member/registerForm.jsp

 @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
         throws ServletException, IOException {
     req.getRequestDispatcher(JSP_PATH).forward(req, resp);
 }

 @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
         throws ServletException, IOException {
     req.setCharacterEncoding("UTF-8");

     String userId   = req.getParameter("user_id");
     String userPw   = req.getParameter("user_pw");
     String confirm  = req.getParameter("confirm_pw");
     String userName = req.getParameter("user_name");
     String gender   = req.getParameter("gender");
     String email    = req.getParameter("email");
     String phone    = req.getParameter("phone");
     String birthStr = req.getParameter("birth_date");

     System.out.printf("[REGISTER] id=%s, email=%s, birth=%s%n", userId, email, birthStr);

     // (생략) 유효성 검사 ... 비번 확인 ...
     com.saeyan.dto.UserVO vo = new com.saeyan.dto.UserVO();
     vo.setUserId(userId); vo.setUserPw(userPw); vo.setUserName(userName);
     vo.setGender(gender); vo.setEmail(email); vo.setPhone(phone);
     if (birthStr != null && !birthStr.isBlank()) {
         try { vo.setBirthDate(new java.text.SimpleDateFormat("yyyy-MM-dd").parse(birthStr)); }
         catch(Exception ignore){}
     }

     int rows = com.saeyan.dao.UserDAO.getInstance().insert(vo);
     System.out.println("[REGISTER] insert rows=" + rows);

     if (rows == 1) {
         resp.sendRedirect(req.getContextPath() + "/login.do");
     } else if (rows == -1) {
         req.setAttribute("errorMessage", "이미 사용 중인 아이디입니다.");
         req.getRequestDispatcher(JSP_PATH).forward(req, resp);
     } else {
         req.setAttribute("errorMessage", "회원가입 처리 중 오류가 발생했습니다.");
         req.getRequestDispatcher(JSP_PATH).forward(req, resp);
     }
 }
}
