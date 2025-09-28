package edu.sufe.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 工具类：检测 MySQL 连接是否成功
 *
 */
public class MySQLConnectionChecker {

    /**
     * 检测 MySQL 连接是否成功
     *
     * @param url      JDBC URL，例如 "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC"
     * @param username 数据库用户名
     * @param password 数据库密码
     * @return true: 成功  false: 失败
     */
    public static boolean checkConnection(String url, String username, String password) {
        // JDBC 4.0+ 会自动加载驱动，不用手动 Class.forName
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            // 如果能拿到连接对象且没抛异常，就算成功
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            // 连接失败时打印错误信息
            System.err.println("MySQL 连接失败：" + e.getMessage());
            return false;
        }
    }

    // 测试方法
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/ds?useSSL=false&serverTimezone=UTC";
        String username = "root";
        String password = "123456";

        boolean success = MySQLConnectionChecker.checkConnection(url, username, password);
        if (success) {
            System.out.println("✅ MySQL 连接成功");
        } else {
            System.out.println("❌ MySQL 连接失败");
        }
    }
}
