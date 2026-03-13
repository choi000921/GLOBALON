package com.saeyan.dto;

import java.util.Date;

public class UserVO {
    private String userId;
    private String userPw;
    private String userName;
    private String gender;
    private Date   birthDate;
    private String email;
    private String phone;
    private int    isadmin;    // ★ 오타 수정: isandmin -> isadmin

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserPw() { return userPw; }
    public void setUserPw(String userPw) { this.userPw = userPw; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // ★ 제대로 반환/설정
    public int getIsadmin() { return isadmin; }
    public void setIsadmin(int isadmin) { this.isadmin = isadmin; }

    @Override
    public String toString() {
        return "UserVO [userId=" + userId + ", userPw=" + userPw + ", userName=" + userName +
               ", gender=" + gender + ", birthDate=" + birthDate +
               ", email=" + email + ", phone=" + phone + ", isadmin=" + isadmin + "]";
    }
}
