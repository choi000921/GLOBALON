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

// index.jsp의 도시 링크(<a href="citySearch.do?city=...">) 요청을 이 서블릿이 처리
@WebServlet("/citySearch.do")
public class CitySearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. 링크에서 보낸 'city' 파라미터 값을 받음 (예: "도쿄")
        String city = request.getParameter("city");
        System.out.println("도시 검색 서블릿이 받은 도시 이름: " + city);
        // 2. DAO 객체를 생성하고, 도시 이름으로 검색하는 새로운 메소드 호출
        TripDAO dao = new TripDAO();
        List<TripPackageDTO> tripList = dao.searchByCity(city);

        // 3. 검색 결과를 request 객체에 "tripList" 라는 이름으로 저장
        request.setAttribute("tripList", tripList);

        // 4. 결과를 보여줄 페이지로 포워딩 (기존의 tripList.jsp 재사용)
        request.getRequestDispatcher("tripList.jsp").forward(request, response);
    }
}