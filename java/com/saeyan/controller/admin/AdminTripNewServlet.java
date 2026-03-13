package com.saeyan.controller.admin;

import com.saeyan.dao.PackageDAO;
import com.saeyan.dto.PackageVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/trip/new")
public class AdminTripNewServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pkgId = req.getParameter("pkgId");
        PackageVO p = PackageDAO.getInstance().findById(pkgId);
        req.setAttribute("pkg", p);
        req.getRequestDispatcher("/trip_form.jsp").forward(req, resp);
    }
}
