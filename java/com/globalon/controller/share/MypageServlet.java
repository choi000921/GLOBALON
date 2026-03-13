package com.saeyan.controller;

import com.saeyan.dao.ReservationDAO;
import com.saeyan.dto.UserReservationDTO;
import com.saeyan.dto.UserVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/mypage.do")
public class MypageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login.do");
            return;
        }
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        if (loginUser.getIsadmin() == 1) {
            request.getRequestDispatcher("/WEB-INF/views/admin/mypage.jsp").forward(request, response);
        } else {
            List<UserReservationDTO> reservations = ReservationDAO.getInstance().findByUser(loginUser.getUserId());
            request.setAttribute("reservations", reservations);
            request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);
        }
    }
}
