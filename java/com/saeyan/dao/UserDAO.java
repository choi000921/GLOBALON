package com.saeyan.dao;

import com.saeyan.dto.UserVO;
import com.example.util.DBManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private UserDAO() {}
    private static final UserDAO instance = new UserDAO();
    public static UserDAO getInstance() { return instance; }

    // 회원가입: isadmin은 DEFAULT 0 (컬럼 생략)
    public int insert(UserVO vo) {
        String sql = "INSERT INTO USER_TABLE "
                   + "(user_id, user_pw, user_name, gender, birth_date, email, phone) "
                   + "VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vo.getUserId());
            ps.setString(2, vo.getUserPw());
            ps.setString(3, vo.getUserName());
            ps.setString(4, vo.getGender());
            if (vo.getBirthDate() != null) {
                ps.setDate(5, new java.sql.Date(vo.getBirthDate().getTime()));
            } else {
                ps.setNull(5, Types.DATE); // ★ 수정: null 날짜 안전 처리
            }
            ps.setString(6, vo.getEmail());
            ps.setString(7, vo.getPhone());
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // 로그인: isadmin 포함해 VO에 채워 넣기
    public UserVO login(String userId, String userPw) {
        String sql = "SELECT user_id, user_pw, user_name, gender, birth_date, email, phone, isadmin "
                   + "FROM USER_TABLE WHERE user_id=? AND user_pw=?";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userId);
            ps.setString(2, userPw);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UserVO vo = new UserVO();
                    vo.setUserId(rs.getString("user_id"));
                    vo.setUserPw(rs.getString("user_pw"));
                    vo.setUserName(rs.getString("user_name"));
                    vo.setGender(rs.getString("gender"));
                    java.sql.Date bd = rs.getDate("birth_date");
                    if (bd != null) vo.setBirthDate(new java.util.Date(bd.getTime()));
                    vo.setEmail(rs.getString("email"));
                    vo.setPhone(rs.getString("phone"));
                    vo.setIsadmin(rs.getInt("isadmin")); // ★ 중요
                    return vo;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // 로그인 실패
    }

    public boolean existsById(String userId) {
        String sql = "SELECT 1 FROM USER_TABLE WHERE user_id=?";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // (옵션) 아이디로 전체 정보 조회
    public UserVO findById(String userId) {
        String sql = "SELECT user_id, user_pw, user_name, gender, birth_date, email, phone, isadmin "
                   + "FROM USER_TABLE WHERE user_id=?";
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UserVO vo = new UserVO();
                    vo.setUserId(rs.getString("user_id"));
                    vo.setUserPw(rs.getString("user_pw"));
                    vo.setUserName(rs.getString("user_name"));
                    vo.setGender(rs.getString("gender"));
                    java.sql.Date bd = rs.getDate("birth_date");
                    if (bd != null) vo.setBirthDate(new java.util.Date(bd.getTime()));
                    vo.setEmail(rs.getString("email"));
                    vo.setPhone(rs.getString("phone"));
                    vo.setIsadmin(rs.getInt("isadmin"));
                    return vo;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
 // ▼ 전체 사용자(관리자 포함) 조회
    public List<UserVO> listAll() {
        String sql = "SELECT user_id, user_name, email, phone, gender, birth_date, NVL(isadmin,0) AS isadmin " +
                     "FROM USER_TABLE " +
                     "ORDER BY isadmin DESC, user_id";
        List<UserVO> list = new ArrayList<>();
        try (Connection conn = DBManager.conn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                UserVO v = new UserVO();
                v.setUserId(rs.getString("user_id"));
                v.setUserName(rs.getString("user_name"));
                v.setEmail(rs.getString("email"));
                v.setPhone(rs.getString("phone"));
                v.setGender(rs.getString("gender"));
                java.sql.Date bd = rs.getDate("birth_date");
                if (bd != null) v.setBirthDate(new java.util.Date(bd.getTime()));
                v.setIsadmin(rs.getInt("isadmin")); // NVL로 null 방지
                list.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
