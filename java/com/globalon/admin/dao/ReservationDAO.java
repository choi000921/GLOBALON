package com.saeyan.dao;

import com.saeyan.dto.UserReservationDTO;
import com.example.util.DBManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {
    private ReservationDAO() {}
    private static final ReservationDAO instance = new ReservationDAO();
    public static ReservationDAO getInstance() { return instance; }

    public List<UserReservationDTO> findByUser(String userId) {
        String sql =
            "SELECT r.RESERVATION_ID, p.TITLE, s.DEPART_DATE, s.RETURN_DATE, p.REGION, " +
            "       r.PEOPLE_COUNT, r.TOTAL_PRICE " +
            "FROM RESERVATION r " +
            "JOIN PACKAGE_SCHEDULE s ON r.SCHEDULE_ID = s.SCHEDULE_ID " +
            "JOIN TOUR_PACKAGE p ON s.PACKAGE_ID = p.PACKAGE_ID " +
            "WHERE r.USER_ID = ? AND NVL(r.STATUS,'PENDING') <> 'CANCELLED' " +
            "ORDER BY r.RESERVED_AT DESC";
        List<UserReservationDTO> list = new ArrayList<>();
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    UserReservationDTO dto = new UserReservationDTO();
                    dto.setReservationId(rs.getLong(1));
                    dto.setPackageTitle(rs.getString(2));
                    dto.setDepartDate(rs.getDate(3));
                    dto.setReturnDate(rs.getDate(4));
                    dto.setRegion(rs.getString(5));
                    dto.setPeopleCount(rs.getInt(6));
                    dto.setTotalPrice(rs.getLong(7));
                    list.add(dto);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
