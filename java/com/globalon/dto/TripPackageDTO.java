// 이 클래스는 com.globalon.dto 와 같은 패키지 안에 만들어주세요.
package com.globalon.dto;

public class TripPackageDTO {

    // DB 테이블의 컬럼명과 똑같이 필드를 만듭니다.
	private String trip_id;
    private String pkg_id;
    private String pkg_name;
    private String trip_country;
    private String trip_city;
    private int price;
    private java.sql.Date start_date; // java.sql.Date 타입을 사용합니다.
    private java.sql.Date end_date;
    private String trip_days;
    private int max_people;
    private String image;

    // Getter와 Setter: private 필드에 접근하기 위한 통로입니다.
    // 이클립스에서 Source > Generate Getters and Setters 메뉴로 쉽게 만들 수 있습니다.
    public String getTrip_id() {
        return pkg_id;
    }
    public void setTrip_id(String Trip_id) {
        this.trip_id = trip_id;
    }
    
    
    public String getPkg_id() {
        return pkg_id;
    }
    public void setPkg_id(String pkg_id) {
        this.pkg_id = pkg_id;
    }
    public String getPkg_name() {
        return pkg_name;
    }
    public void setPkg_name(String pkg_name) {
        this.pkg_name = pkg_name;
    }
    public String getTrip_country() {
        return trip_country;
    }
    public void setTrip_country(String trip_country) {
        this.trip_country = trip_country;
    }
    public String getTrip_city() {
        return trip_city;
    }
    public void setTrip_city(String trip_city) {
        this.trip_city = trip_city;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public java.sql.Date getStart_date() {
        return start_date;
    }
    public void setStart_date(java.sql.Date start_date) {
        this.start_date = start_date;
    }
    public java.sql.Date getEnd_date() {
        return end_date;
    }
    public void setEnd_date(java.sql.Date end_date) {
        this.end_date = end_date;
    }
    public String getTrip_days() {
        return trip_days;
    }
    public void setTrip_days(String trip_days) {
        this.trip_days = trip_days;
    }
    public int getMax_people() {
        return max_people;
    }
    public void setMax_people(int max_people) {
        this.max_people = max_people;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
}