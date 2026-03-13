package com.saeyan.dao;

import com.saeyan.dto.PackageVO;
import com.example.util.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PackageDAO {
    private PackageDAO() {}
    private static final PackageDAO instance = new PackageDAO();
    public static PackageDAO getInstance() { return instance; }

    // 1=성공, -1=PK중복, 0=기타오류
    public int insert(PackageVO v) {
        String sql = "INSERT INTO PACKAGE_TABLE (pkg_id,pkg_name,trip_country,trip_city,image," +
                     " day1,day2,day3,day4,day5,day6,day7,day8,day9) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getPkgId());
            ps.setString(2, v.getPkgName());
            ps.setString(3, v.getTripCountry());
            ps.setString(4, v.getTripCity());
            ps.setString(5, v.getImage());
            ps.setString(6, v.getDay1());
            ps.setString(7, v.getDay2());
            ps.setString(8, v.getDay3());
            ps.setString(9,  v.getDay4());
            ps.setString(10, v.getDay5());
            ps.setString(11, v.getDay6());
            ps.setString(12, v.getDay7());
            ps.setString(13, v.getDay8());
            ps.setString(14, v.getDay9());
            return ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            return -1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<PackageVO> listAll() {
        String sql = "SELECT pkg_id,pkg_name,trip_country,trip_city,image FROM PACKAGE_TABLE ORDER BY pkg_id";
        List<PackageVO> list = new ArrayList<>();
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PackageVO v = new PackageVO();
                v.setPkgId(rs.getString("pkg_id"));
                v.setPkgName(rs.getString("pkg_name"));
                v.setTripCountry(rs.getString("trip_country"));
                v.setTripCity(rs.getString("trip_city"));
                v.setImage(rs.getString("image"));
                list.add(v);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public PackageVO findById(String pkgId) {
        String sql = "SELECT * FROM PACKAGE_TABLE WHERE pkg_id=?";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pkgId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PackageVO v = new PackageVO();
                    v.setPkgId(rs.getString("pkg_id"));
                    v.setPkgName(rs.getString("pkg_name"));
                    v.setTripCountry(rs.getString("trip_country"));
                    v.setTripCity(rs.getString("trip_city"));
                    v.setImage(rs.getString("image"));
                    v.setDay1(rs.getString("day1"));
                    v.setDay2(rs.getString("day2"));
                    v.setDay3(rs.getString("day3"));
                    v.setDay4(rs.getString("day4"));
                    v.setDay5(rs.getString("day5"));
                    v.setDay6(rs.getString("day6"));
                    v.setDay7(rs.getString("day7"));
                    v.setDay8(rs.getString("day8"));
                    v.setDay9(rs.getString("day9"));
                    return v;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}
