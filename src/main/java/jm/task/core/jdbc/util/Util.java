package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    // реализуйте настройку соеденения с БД

    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydatabase?useSSL=false&serverTimezone=UTC";
    private static final String BD_USER = "root";
    private static final String BD_PASS = "568K32lmt91LL";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DB_URL,
                BD_USER,
                BD_PASS
        );
    }

    public void testConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("Подключение к БД успешно: " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к БД: " + e.getMessage());
        }
    }
}
