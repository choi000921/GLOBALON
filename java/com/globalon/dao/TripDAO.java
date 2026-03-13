package com.globalon.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.example.util.DBManager;
import com.globalon.dto.PackageDetailDTO;
import com.globalon.dto.TripPackageDTO;

public class TripDAO {
    
 // TripDAO.java 파일 안에 이 메소드를 추가해주세요.

    /**
     * trip_id를 기반으로 패키지의 모든 상세 정보를 조회하는 메소드
     * @param tripId 조회할 상품의 ID
     * @return PackageDetailDTO 객체
     */
    public PackageDetailDTO getPackageDetailById(String tripId) {
        PackageDetailDTO detailDto = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // trip_id를 조건으로 두 테이블을 JOIN하여 모든 정보를 가져옵니다.
        String sql = 
        		"SELECT *    FROM TRIP_TABLE t     JOIN PACKAGE_TABLE p ON t.pkg_id = p.pkg_id    WHERE t.pkg_id = ?";


        try {
            conn = DBManager.getConnection();
            pstmt = conn.prepareStatement(sql);
          
            pstmt.setString(1, tripId);
            rs = pstmt.executeQuery();
           

            if (rs.next()) {
            	
                detailDto = new PackageDetailDTO();
                // TRIP_TABLE 정보
                detailDto.setTrip_id(rs.getString("trip_id"));
                detailDto.setStart_date(rs.getDate("start_date"));
                detailDto.setEnd_date(rs.getDate("end_date"));
                detailDto.setTrip_days(rs.getString("trip_days"));
                detailDto.setPrice(rs.getInt("price"));
                detailDto.setMax_people(rs.getInt("max_people"));
                
                // PACKAGE_TABLE 정보
                detailDto.setPkg_id(rs.getString("pkg_id"));
                detailDto.setPkg_name(rs.getString("pkg_name"));
                detailDto.setTrip_country(rs.getString("trip_country"));
                detailDto.setTrip_city(rs.getString("trip_city"));
                detailDto.setImage(rs.getString("image"));
                detailDto.setDay1(rs.getString("day1"));
                detailDto.setDay2(rs.getString("day2"));
                detailDto.setDay3(rs.getString("day3"));
                detailDto.setDay4(rs.getString("day4"));
                detailDto.setDay5(rs.getString("day5"));
                detailDto.setDay6(rs.getString("day6"));
                detailDto.setDay7(rs.getString("day7"));
                detailDto.setDay8(rs.getString("day8"));
                detailDto.setDay9(rs.getString("day9"));
                System.out.println("--- DAO ---");
                System.out.println("1일차 데이터: " + detailDto.getDay1());
                System.out.println("2일차 데이터: " + detailDto.getDay2());

            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return detailDto;
    }

    

        /**
         * PACKAGE_TABLE에 있는 모든 국가와 각 국가별 대표 도시 목록(최대 7개)을 가져오는 메소드
         * @return 국가를 Key, 도시 List를 Value로 갖는 Map
         */
        public Map<String, List<String>> getCountryCityMap() {
            // LinkedHashMap은 입력된 순서를 보장해주는 Map입니다.
            Map<String, List<String>> countryCityMap = new LinkedHashMap<>();
            Connection conn = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;

            // 모든 국가와 도시의 조합을 중복 없이 가져와서 정렬합니다.
            String sql = "SELECT DISTINCT trip_country, trip_city " +
                         "FROM PACKAGE_TABLE " +
                         "ORDER BY trip_country, trip_city";

            try {
                conn = DBManager.getConnection();
                pstmt = conn.prepareStatement(sql);
                rs = pstmt.executeQuery();

                while (rs.next()) {
                    String country = rs.getString("trip_country");
                    String city = rs.getString("trip_city");

                    // ▼▼▼▼▼ 이 코드를 추가하여 쉼표 뒤 텍스트를 제거합니다 ▼▼▼▼▼
                    if (city.contains(",")) {
                        city = city.split(",")[0].trim(); // 쉼표로 자른 후 첫 번째 요소만 사용하고, 공백 제거
                    }
                    // ▲▲▲▲▲ 여기까지 추가 ▲▲▲▲▲

                    if (!countryCityMap.containsKey(country)) {
                        countryCityMap.put(country, new ArrayList<>());
                    }
                    
                    List<String> cityList = countryCityMap.get(country);
                    
                    // 중복된 도시 이름이 들어가지 않도록 체크하는 로직 추가
                    if (cityList.size() < 3 && !cityList.contains(city)) { 
                        cityList.add(city);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                // 자원 해제
                try {
                    if (rs != null) rs.close();
                    if (pstmt != null) pstmt.close();
                    if (conn != null) conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            return countryCityMap;
        }
    

    /**
     * 키워드가 상품명, 국가, 도시에 포함된 모든 여행 상품을 검색하는 메소드
     * @param keyword 사용자가 입력한 검색어
     * @return TripPackageDTO 객체들을 담은 List
     */
    public List<TripPackageDTO> searchByKeyword(String keyword) {
        List<TripPackageDTO> tripList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 상품명(pkg_name), 국가(trip_country), 도시(trip_city)를 모두 검색
        String sql = "SELECT " +
                     "    t.trip_id, t.start_date, t.end_date, t.trip_days, t.price, t.max_people, " +
                     "    p.pkg_id, p.pkg_name, p.trip_country, p.trip_city, p.image " +
                     "FROM TRIP_TABLE t " +
                     "JOIN PACKAGE_TABLE p ON t.pkg_id = p.pkg_id " +
                     "WHERE p.pkg_name LIKE ? OR p.trip_country LIKE ? OR p.trip_city LIKE ? " +
                     "ORDER BY t.start_date";

        try {
            conn = DBManager.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            // 3개의 ?에 모두 동일한 키워드를 설정합니다.
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            pstmt.setString(3, "%" + keyword + "%");

            rs = pstmt.executeQuery();

            while (rs.next()) {
                TripPackageDTO dto = new TripPackageDTO();
                // DTO에 데이터 담는 로직은 다른 메소드와 동일
                dto.setTrip_id(rs.getString("trip_id"));
                dto.setStart_date(rs.getDate("start_date"));
                dto.setEnd_date(rs.getDate("end_date"));
                dto.setTrip_days(rs.getString("trip_days"));
                dto.setPrice(rs.getInt("price"));
                dto.setMax_people(rs.getInt("max_people"));
                dto.setPkg_id(rs.getString("pkg_id"));
                dto.setPkg_name(rs.getString("pkg_name"));
                dto.setTrip_country(rs.getString("trip_country"));
                dto.setTrip_city(rs.getString("trip_city"));
                dto.setImage(rs.getString("image"));
                tripList.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return tripList;
    }

    /**
     * 사용자가 선택한 기간과 겹치는 여행 상품을 DB에서 검색하는 메소드
     * @param startDateStr 시작일 (YYYY-MM-DD 형식의 문자열)
     * @param endDateStr 종료일 (YYYY-MM-DD 형식의 문자열)
     * @return TripPackageDTO 객체들을 담은 List
     */
    public List<TripPackageDTO> searchByCity(String city) {
        List<TripPackageDTO> tripList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // trip_city 컬럼에 검색어가 '포함'된 모든 패키지를 찾기 위해 LIKE 사용
        String sql = "SELECT " +
                     "    t.trip_id, t.start_date, t.end_date, t.trip_days, t.price, t.max_people, " +
                     "    p.pkg_id, p.pkg_name, p.trip_country, p.trip_city, p.image " +
                     "FROM TRIP_TABLE t " +
                     "JOIN PACKAGE_TABLE p ON t.pkg_id = p.pkg_id " +
                     "WHERE p.trip_city LIKE ? " +
                     "ORDER BY t.start_date";

        try {
            conn = DBManager.getConnection();
            pstmt = conn.prepareStatement(sql);
            // 파라미터 설정: "%" + city + "%" -> city 양 옆에 와일드카드(%)를 붙여 '포함' 검색을 함
            pstmt.setString(1, "%" + city + "%");

            rs = pstmt.executeQuery();

            while (rs.next()) {
                TripPackageDTO dto = new TripPackageDTO();
                // DTO에 데이터 담는 로직은 searchTripsByDate와 동일
                dto.setTrip_id(rs.getString("trip_id"));
                dto.setStart_date(rs.getDate("start_date"));
                dto.setEnd_date(rs.getDate("end_date"));
                dto.setTrip_days(rs.getString("trip_days"));
                dto.setPrice(rs.getInt("price"));
                dto.setMax_people(rs.getInt("max_people"));
                dto.setPkg_id(rs.getString("pkg_id"));
                dto.setPkg_name(rs.getString("pkg_name"));
                dto.setTrip_country(rs.getString("trip_country"));
                dto.setTrip_city(rs.getString("trip_city"));
                dto.setImage(rs.getString("image"));
                tripList.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return tripList;
    }
    public List<TripPackageDTO> searchTripsByDate(String startDateStr, String endDateStr) {
    	
    	System.out.println(startDateStr + " : " + endDateStr);
        List<TripPackageDTO> tripList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // SQL 쿼리: TO_DATE 함수를 사용하여 문자열을 날짜로 명시적 변환
        String sql = "SELECT " +
                     "    t.trip_id, t.start_date, t.end_date, t.trip_days, t.price, t.max_people, " +
                     "    p.pkg_id, p.pkg_name, p.trip_country, p.trip_city, p.image " +
                     "FROM TRIP_TABLE t " +
                     "JOIN PACKAGE_TABLE p ON t.pkg_id = p.pkg_id " +
                     "WHERE t.start_date <= TO_DATE(?, 'YYYY-MM-DD') AND t.end_date >= TO_DATE(?, 'YYYY-MM-DD') " +
                     "ORDER BY t.start_date";

        try {
            conn = DBManager.getConnection();

            // PreparedStatement 생성 및 파라미터 설정
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, endDateStr);   // 첫 번째 ?에는 종료일 문자열
            pstmt.setString(2, startDateStr); // 두 번째 ?에는 시작일 문자열

            // 쿼리 실행
            rs = pstmt.executeQuery();

            // 결과(ResultSet)를 DTO에 담아 리스트에 추가
            while (rs.next()) {
                TripPackageDTO dto = new TripPackageDTO();
                dto.setTrip_id(rs.getString("trip_id"));
                dto.setStart_date(rs.getDate("start_date"));
                dto.setEnd_date(rs.getDate("end_date"));
                dto.setTrip_days(rs.getString("trip_days"));
                dto.setPrice(rs.getInt("price"));
                dto.setMax_people(rs.getInt("max_people"));
                dto.setPkg_id(rs.getString("pkg_id"));
                dto.setPkg_name(rs.getString("pkg_name"));
                dto.setTrip_country(rs.getString("trip_country"));
                dto.setTrip_city(rs.getString("trip_city"));
                dto.setImage(rs.getString("image"));
                tripList.add(dto);
            }
        } catch (Exception e) {
            e.printStackTrace(); // 실제 서비스에서는 로깅 프레임워크 사용 권장
        } finally {
            // 자원 해제 (순서 중요: ResultSet -> PreparedStatement -> Connection)
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return tripList;
    }
}