import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Petugas
 * Bertanggung jawab dalam pembuatan antrian pasien
 */
public class Petugas {

    // Nama petugas yang sedang bertugas
    private String namaPetugas;

    // Membuat objek petugas
    public Petugas(String namaPetugas) {
        this.namaPetugas = namaPetugas;
    }

    // Membuat objek antrian berdasarkan kategori pasien
    public Antrian buatAntrian(Pasien pasien) throws Exception {

        if (pasien == null)
            throw new IllegalArgumentException("Pasien tidak boleh null");

        KategoriPasien kategori = pasien.getKategori();
        if (kategori == null)
            throw new IllegalArgumentException("Kategori pasien belum ditentukan");

        switch (kategori) {
            case DARURAT:
                return new AntrianDarurat(pasien, "A1-" + pasien.getIdPasien());
            case BERAT:
                return new AntrianBerat(pasien, "A2-" + pasien.getIdPasien());
            case SEDANG:
                return new AntrianSedang(pasien, "A3-" + pasien.getIdPasien());
            case RINGAN:
                return new AntrianRingan(pasien, "A4-" + pasien.getIdPasien());
            default:
                throw new IllegalArgumentException(
                        "Kategori pasien tidak dikenali: " + kategori
                );
        }
    }

    // Format waktu (opsional, untuk tampilan laporan)
    public String formatWaktu(Date date) {
        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return sdf.format(date);
    }

    // Mengembalikan nama petugas
    public String getNamaPetugas() {
        return namaPetugas;
    }

    // Mengubah nama petugas
    public void setNamaPetugas(String namaPetugas) {
        this.namaPetugas = namaPetugas;
    }

    // Proses registrasi pasien ke sistem antrian
    public void registrasiPasien(ManajemenAntrian manajemen,
                                 Pasien pasien,
                                 String kategori) {

        try {
            Antrian antrian = buatAntrian(pasien);
            manajemen.tambahAntrian(antrian);

            System.out.println(
                "Pasien berhasil ditambahkan: " +
                pasien.getNama() +
                " | Antrian: " +
                antrian.getJenisAntrian()
            );

        } catch (Exception e) {
            System.out.println(
                "Gagal registrasi pasien: " + e.getMessage()
            );
        }
    }
}