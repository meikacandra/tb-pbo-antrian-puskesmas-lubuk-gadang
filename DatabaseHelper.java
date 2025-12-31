import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseHelper {

    // Konfigurasi database
    private static final String URL = "jdbc:mysql://localhost:3306/puskesmas";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Load driver MySQL
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver MySQL berhasil dimuat");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL tidak ditemukan");
        }
    }

    // Membuat koneksi ke database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Cek koneksi database
    public static void checkConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("Koneksi ke database berhasil");
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}