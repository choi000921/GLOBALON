package com.globalon.controller.user;

import java.io.IOException;
import java.util.List;

import com.globalon.dao.TripDAO;
import com.globalon.dto.TripPackageDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search.do")
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * GET 방식으로 날짜 검색 요청을 처리
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // 1. JSP에서 보낸 날짜 파라미터를 문자열(String) 형태로 받음
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        
        System.out.println("처음 받는 값 : " + startDateStr + " : " + endDateStr);
        // 2. DAO 객체를 생성하고, 받은 날짜 문자열을 그대로 전달하여 검색 메소드 호출
        TripDAO dao = new TripDAO();
        List<TripPackageDTO> tripList = dao.searchTripsByDate(startDateStr, endDateStr);
        
        System.out.println(tripList);

        // 3. DAO로부터 받은 검색 결과를 request 객체에 "tripList"라는 이름으로 저장
        request.setAttribute("tripList", tripList);

        // 4. 결과를 화면에 보여줄 tripList.jsp 페이지로 요청과 응답 객체를 전달 (포워딩)
        request.getRequestDispatcher("tripList.jsp").forward(request, response);
    }
}