package com.movieapp.util;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class DbTool {
    private static String DB_DRIVER;
    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASSWORD;

    static {
        try (InputStream is = DbTool.class.getClassLoader()
                .getResourceAsStream("database.properties")) {
            Properties props = new Properties();
            props.load(is);
            DB_DRIVER = props.getProperty("driver");
            DB_URL = props.getProperty("url");
            DB_USER = props.getProperty("user");
            DB_PASSWORD = props.getProperty("password");
            Class.forName(DB_DRIVER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void close(ResultSet rs) {
        if (rs != null) try { rs.close(); } catch (SQLException e) {}
    }
    public static void close(PreparedStatement ps) {
        if (ps != null) try { ps.close(); } catch (SQLException e) {}
    }
    public static void close(Connection conn) {
        if (conn != null) try { conn.close(); } catch (SQLException e) {}
    }
    public static void close(ResultSet rs, PreparedStatement ps, Connection conn) {
        close(rs); close(ps); close(conn);
    }
    public static void close(PreparedStatement ps, Connection conn) {
        close(ps); close(conn);
    }
}