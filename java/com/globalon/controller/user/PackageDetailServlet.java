package com.globalon.controller.user;

import java.io.IOException;
import com.globalon.dao.TripDAO;
import com.globalon.dto.PackageDetailDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/packageDetail.do")
public class PackageDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. triplist.jsp에서 보낸 'trip_id' 파라미터 값을 받습니다.
        String tripId = request.getParameter("trip_id");
        System.out.println(tripId);

        // 2. DAO를 통해 해당 ID의 패키지 상세 정보를 가져옵니다.
        TripDAO dao = new TripDAO();
        PackageDetailDTO packageDetail = dao.getPackageDetailById(tripId);
        System.out.println("--- Servlet ---");
        if (packageDetail != null) {
            System.out.println("1일차 데이터: " + packageDetail.getDay1());
            System.out.println("2일차 데이터: " + packageDetail.getDay2());
        } else {
            System.out.println("DAO로부터 받은 packageDetail 객체가 null입니다.");
        }

        // 3. 조회된 상세 정보를 request 객체에 "packageDetail" 이라는 이름으로 저장합니다.
        request.setAttribute("packageDetail", packageDetail);

        // 4. 상세 정보를 보여줄 packageDetail.jsp 페이지로 포워딩합니다.
        request.getRequestDispatcher("/packageDetail.jsp").forward(request, response);
    }
}