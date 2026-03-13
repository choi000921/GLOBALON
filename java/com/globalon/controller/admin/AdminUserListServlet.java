package com.saeyan.controller.admin;

import com.saeyan.dao.UserDAO;
import com.saeyan.dto.UserVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/user/list")
public class AdminUserListServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<UserVO> users = UserDAO.getInstance().listAll(); // ★ 전체 조회

        req.setAttribute("users", users);
        // 현재 구조상 관리자 JSP들은 웹앱 루트에 있음
        req.getRequestDispatcher("/user_list.jsp").forward(req, resp);
    }
}
