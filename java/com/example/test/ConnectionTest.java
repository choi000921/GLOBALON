package com.example.test;

import java.sql.Connection;
import com.example.util.DBManager;

public class ConnectionTest {
    public static void main(String[] args) {
        try (Connection c = DBManager.getConnection()) {
            System.out.println("OK! " + c);
        } catch (Exception e) {
            e.printStackTrace();  // URL/계정/드라이버 문제면 여기서 바로 확인
        }
    }
}
