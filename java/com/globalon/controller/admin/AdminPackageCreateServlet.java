package com.globalon.controller.admin;

import com.saeyan.dao.PackageDAO;
import com.saeyan.dto.PackageVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/package/create")
public class AdminPackageCreateServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        PackageVO v = new PackageVO();
        v.setPkgId(req.getParameter("pkg_id"));
        v.setPkgName(req.getParameter("pkg_name"));
        v.setTripCountry(req.getParameter("trip_country"));
        v.setTripCity(req.getParameter("trip_city"));

        // 이미지 경로 정규화
        String img = req.getParameter("image");
        if (img != null && !img.isBlank()) {
            img = img.trim();
            if (!img.startsWith("/") && !img.startsWith("http")) {
                img = "/upload/" + img;   // 파일명만 오면 접두
            }
            v.setImage(img);
        } else {
            v.setImage(null);
        }

        v.setDay1(req.getParameter("day1"));
        v.setDay2(req.getParameter("day2"));
        v.setDay3(req.getParameter("day3"));
        v.setDay4(req.getParameter("day4"));
        v.setDay5(req.getParameter("day5"));
        v.setDay6(req.getParameter("day6"));
        v.setDay7(req.getParameter("day7"));
        v.setDay8(req.getParameter("day8"));
        v.setDay9(req.getParameter("day9"));

        int rows = PackageDAO.getInstance().insert(v);
        HttpSession s = req.getSession();

        if (rows == 1) {
            s.setAttribute("flash", "패키지가 등록되었습니다.");
            resp.sendRedirect(req.getContextPath() + "/admin/package/list");
            return;
        }

        req.setAttribute("form", v);
        if (rows == -1) req.setAttribute("errorMessage", "패키지 ID가 중복입니다.");
        else            req.setAttribute("errorMessage", "등록 중 오류가 발생했습니다.");
        // ★ 루트 JSP
        req.getRequestDispatcher("/package_form.jsp").forward(req, resp);
    }
}
