package com.saeyan.dao;

import com.saeyan.dto.TripVO;
import com.example.util.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TripDAO {
    private TripDAO() {}
    private static final TripDAO instance = new TripDAO();
    public static TripDAO getInstance() { return instance; }

    // 1=성공, -1=PK중복, 0=기타
    public int insert(TripVO t) {
        String sql = "INSERT INTO TRIP_TABLE (trip_id,pkg_id,start_date,end_date,price,max_people) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getTripId());
            ps.setString(2, t.getPkgId());
            if (t.getStartDate()!=null) ps.setDate(3, new java.sql.Date(t.getStartDate().getTime()));
            else ps.setNull(3, Types.DATE);
            if (t.getEndDate()!=null) ps.setDate(4, new java.sql.Date(t.getEndDate().getTime()));
            else ps.setNull(4, Types.DATE);
            ps.setLong(5, t.getPrice());
            ps.setInt(6, t.getMaxPeople());
            return ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            return -1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<TripVO> listByPackage(String pkgId) {
        String sql = "SELECT trip_id,pkg_id,start_date,end_date,price,max_people,trip_days " +
                     "FROM TRIP_TABLE WHERE pkg_id=? ORDER BY start_date";
        List<TripVO> list = new ArrayList<>();
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pkgId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TripVO t = new TripVO();
                    t.setTripId(rs.getString("trip_id"));
                    t.setPkgId(rs.getString("pkg_id"));
                    t.setStartDate(rs.getDate("start_date"));
                    t.setEndDate(rs.getDate("end_date"));
                    t.setPrice(rs.getLong("price"));
                    t.setMaxPeople(rs.getInt("max_people"));
                    t.setTripDays(rs.getString("trip_days")); // 가상 컬럼
                    list.add(t);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
