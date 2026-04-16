import java.sql.*;

public class Koneksi {

    private static final String URL = "jdbc:mariadb://localhost:3306/toko_roti";
    private static final String USER = "dbuser";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi berhasil!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Koneksi gagal!");
            e.printStackTrace();
            return null;
        }

    }

}