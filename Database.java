import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database
 * Koneksi ke database MySQL
 */
public class Database {

    // Konfigurasi database
    private static final String URL  = "jdbc:mysql://localhost:3306/puskesmas";
    private static final String USER = "root";
    private static final String PASS = ""; // password kosong

    // Membuat koneksi ke database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}