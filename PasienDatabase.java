import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola data pasien di database
 * (insert, read, update, delete)
 */
public class PasienDatabase {

    
    // INSERT DATA PASIEN
    public boolean insertPasien(Pasien pasien) {

        String sql = "INSERT INTO pasien " +
                     "(id_pasien, nama, kategori, lansia, ibu_hamil, disabilitas, waktu_datang) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Generate ID pasien otomatis
            String newId = generateNextId(conn);
            pasien.setIdPasien(newId);

            ps.setString(1, pasien.getIdPasien());
            ps.setString(2, pasien.getNama());
            ps.setString(3, pasien.getKategori().name());
            ps.setBoolean(4, pasien.isLansia());
            ps.setBoolean(5, pasien.isIbuHamil());
            ps.setBoolean(6, pasien.isDisabilitas());

            // Waktu datang pasien
            if (pasien.getWaktuDatang() == null) {
                ps.setTimestamp(7, Timestamp.valueOf(java.time.LocalDateTime.now()));
            } else {
                ps.setTimestamp(7, Timestamp.valueOf(pasien.getWaktuDatang()));
            }

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Gagal insert pasien: " + e.getMessage());
            return false;
        }
    }

    // AMBIL SEMUA DATA PASIEN
    public List<Pasien> getAllPasien() {

        List<Pasien> list = new ArrayList<>();
        String sql = "SELECT * FROM pasien ORDER BY waktu_datang ASC";

        try (Connection conn = DatabaseHelper.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToPasien(rs));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data pasien: " + e.getMessage());
        }

        return list;
    }

    
    // AMBIL PASIEN BERDASARKAN ID
    public Pasien getPasienById(String idPasien) {

        String sql = "SELECT * FROM pasien WHERE id_pasien = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idPasien);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToPasien(rs);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil pasien: " + e.getMessage());
        }

        return null;
    }

    // UPDATE DATA PASIEN
    public boolean updatePasien(Pasien pasien) {

        String sql = "UPDATE pasien SET nama=?, kategori=?, lansia=?, ibu_hamil=?, disabilitas=? " +
                     "WHERE id_pasien=?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pasien.getNama());
            ps.setString(2, pasien.getKategori().name());
            ps.setBoolean(3, pasien.isLansia());
            ps.setBoolean(4, pasien.isIbuHamil());
            ps.setBoolean(5, pasien.isDisabilitas());
            ps.setString(6, pasien.getIdPasien());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal update pasien: " + e.getMessage());
            return false;
        }
    }

    
    // HAPUS DATA PASIEN
    public boolean deletePasien(String idPasien) {

        String sql = "DELETE FROM pasien WHERE id_pasien = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idPasien);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal hapus pasien: " + e.getMessage());
            return false;
        }
    }

    
    // GENERATE ID PASIEN
    private String generateNextId(Connection conn) throws SQLException {

        String sql = "SELECT MAX(id_pasien) FROM pasien";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next() && rs.getString(1) != null) {
                String lastId = rs.getString(1); // contoh: PSN-0123
                int nomor = Integer.parseInt(lastId.substring(4));
                return String.format("PSN-%04d", nomor + 1);
            }

            return "PSN-0001";
        }
    }

    
    // KONVERSI RESULTSET KE OBJEK PASIEN
    private Pasien mapResultSetToPasien(ResultSet rs) throws SQLException {

        Pasien pasien = new Pasien(
                rs.getString("nama"),
                KategoriPasien.valueOf(rs.getString("kategori")),
                rs.getBoolean("lansia"),
                rs.getBoolean("ibu_hamil"),
                rs.getBoolean("disabilitas")
        );

        pasien.setIdPasien(rs.getString("id_pasien"));

        Timestamp ts = rs.getTimestamp("waktu_datang");
        if (ts != null) {
            pasien.setWaktuDatang(ts.toLocalDateTime());
        }

        return pasien;
    }
}