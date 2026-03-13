package com.saeyan.controller.admin;

import com.saeyan.dao.PackageDAO;
import com.saeyan.dto.PackageVO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/package/list")
public class AdminPackageListServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<PackageVO> list = PackageDAO.getInstance().listAll();
        req.setAttribute("list", list);
        req.getRequestDispatcher("/package_list.jsp").forward(req, resp);
    }
}
