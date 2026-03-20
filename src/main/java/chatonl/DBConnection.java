package chatonl;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/chatdb",
                "postgres",
                "123456" // 🔥 đổi thành mật khẩu của bạn
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}