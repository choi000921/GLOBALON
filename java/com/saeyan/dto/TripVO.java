package com.saeyan.dto;

import java.util.Date;

public class TripVO {
    private String tripId;
    private String pkgId;
    private Date startDate;
    private Date endDate;
    private long price;
    private int maxPeople;
    private String tripDays; // TRIP_TABLE 가상 컬럼 읽기용

    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }
    public String getPkgId() { return pkgId; }
    public void setPkgId(String pkgId) { this.pkgId = pkgId; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }
    public int getMaxPeople() { return maxPeople; }
    public void setMaxPeople(int maxPeople) { this.maxPeople = maxPeople; }
    public String getTripDays() { return tripDays; }
    public void setTripDays(String tripDays) { this.tripDays = tripDays; }
}
