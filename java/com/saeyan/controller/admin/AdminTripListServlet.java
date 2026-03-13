package com.saeyan.controller.admin;

import com.saeyan.dao.PackageDAO;
import com.saeyan.dao.TripDAO;
import com.saeyan.dto.PackageVO;
import com.saeyan.dto.TripVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet("/admin/trip/list")
public class AdminTripListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String pkgId = req.getParameter("pkgId");
        System.out.println("[TripList] pkgId=" + pkgId);

        // 1) pkgId가 없으면 상품 목록으로 돌려보냄
        if (pkgId == null || pkgId.isBlank()) {
            req.getSession().setAttribute("flash", "패키지 정보가 없습니다. 상품 목록에서 다시 시도하세요.");
            resp.sendRedirect(req.getContextPath() + "/admin/package/list");
            return;
        }

        // 2) 패키지 존재 여부 확인
        PackageVO pkg = PackageDAO.getInstance().findById(pkgId);
        if (pkg == null) {
            req.getSession().setAttribute("flash", "존재하지 않는 패키지입니다: " + pkgId);
            resp.sendRedirect(req.getContextPath() + "/admin/package/list");
            return;
        }

        // 3) 일정 목록 조회
        List<TripVO> trips = TripDAO.getInstance().listByPackage(pkgId);
        if (trips == null) trips = Collections.emptyList();

        System.out.println("[TripList] pkg=" + pkg.getPkgId() + ", trips=" + trips.size());

        // 4) 뷰로 전달
        req.setAttribute("pkg", pkg);
        req.setAttribute("trips", trips);
        req.getRequestDispatcher("/trip_list.jsp").forward(req, resp);
    }
}
