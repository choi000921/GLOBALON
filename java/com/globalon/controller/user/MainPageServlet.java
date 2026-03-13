package com.globalon.controller.user;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.globalon.dao.TripDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 중요: 이 서블릿이 "/main.do" 요청을 담당하도록 설정합니다.
@WebServlet("/main.do") // 여기가 "/main.do"여야 합니다.
public class MainPageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        TripDAO dao = new TripDAO();
        Map<String, List<String>> countryCityMap = dao.getCountryCityMap();
        request.setAttribute("countryCityMap", countryCityMap);

        // JSP 파일의 실제 위치로 포워딩 경로를 정확히 지정합니다.
        // 현재 파일 구조상 index.jsp가 WEB-INF 바로 아래에 있으므로 아래와 같습니다.
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}