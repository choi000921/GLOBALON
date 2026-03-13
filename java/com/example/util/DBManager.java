package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBManager {

    private static final String ENV_DRIVER = "GLOBALON_DB_DRIVER";
    private static final String ENV_URL = "GLOBALON_DB_URL";
    private static final String ENV_USER = "GLOBALON_DB_USER";
    private static final String ENV_PASS = "GLOBALON_DB_PASS";

    private static String envOrProp(String key) {
        String v = System.getProperty(key);
        if (v != null && !v.isBlank()) return v.trim();
        v = System.getenv(key);
        if (v != null && !v.isBlank()) return v.trim();
        return null;
    }

    private static String require(String key, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("[DB] Missing required config: " + key
                    + " (set as JVM -D" + key + "=... or environment variable " + key + ")");
        }
        return value;
    }

    static {
        try {
            String driver = envOrProp(ENV_DRIVER);
            if (driver == null) {
                driver = "oracle.jdbc.OracleDriver";
            }
            Class.forName(driver);
            System.out.println("[DB] Oracle Driver loaded");
        } catch (ClassNotFoundException e) {
            // 드라이버 못 찾으면 바로 원인 보이게
            throw new RuntimeException("[DB] Oracle Driver load failed: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        // 실패시 SQLException을 던짐 → 결코 null 반환하지 않음
        String url = require(ENV_URL, envOrProp(ENV_URL));
        String user = require(ENV_USER, envOrProp(ENV_USER));
        String pass = require(ENV_PASS, envOrProp(ENV_PASS));

        Connection conn = DriverManager.getConnection(url, user, pass);
        // 디버그용 한 줄 (원하면 주석)
        // System.out.println("[DB] Connected: " + (conn != null));
        return conn;
    }

    // 프로젝트 내 혼용 대비 별칭 제공
    public static Connection conn() throws SQLException {
        return getConnection();
    }
}
