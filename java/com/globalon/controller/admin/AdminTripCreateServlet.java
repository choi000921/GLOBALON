package com.saeyan.controller.admin;

import com.saeyan.dao.TripDAO;
import com.saeyan.dto.TripVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.text.SimpleDateFormat;

@WebServlet("/admin/trip/create")
public class AdminTripCreateServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String pkgId = req.getParameter("pkg_id");
        String tripId = req.getParameter("trip_id");
        String start = req.getParameter("start_date"); // yyyy-MM-dd
        String end   = req.getParameter("end_date");
        String price = req.getParameter("price");
        String maxP  = req.getParameter("max_people");

        TripVO t = new TripVO();
        t.setPkgId(pkgId);
        t.setTripId(tripId);

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            if (start != null && !start.isBlank()) t.setStartDate(sdf.parse(start));
            if (end   != null && !end.isBlank())   t.setEndDate(sdf.parse(end));
        } catch (Exception ignore) {}

        try { t.setPrice(Long.parseLong(price)); } catch (Exception e) { t.setPrice(0); }
        try { t.setMaxPeople(Integer.parseInt(maxP)); } catch (Exception e) { t.setMaxPeople(0); }

        int rows = TripDAO.getInstance().insert(t);
        HttpSession s = req.getSession();
        if (rows == 1) {
            s.setAttribute("flash", "일정이 등록되었습니다.");
            resp.sendRedirect(req.getContextPath() + "/admin/trip/list?pkgId=" + pkgId);
        } else if (rows == -1) {
            req.setAttribute("errorMessage", "일정 ID가 중복입니다.");
            req.setAttribute("pkgId", pkgId);
            req.setAttribute("form", t);
            req.getRequestDispatcher("/WEB-INF/views/admin/trip_form.jsp").forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "등록 중 오류가 발생했습니다.");
            req.setAttribute("pkgId", pkgId);
            req.setAttribute("form", t);
            req.getRequestDispatcher("/trip_form.jsp").forward(req, resp);
        }
    }
}
