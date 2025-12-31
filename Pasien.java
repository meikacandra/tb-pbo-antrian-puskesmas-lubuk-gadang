import java.time.LocalDateTime;

public class Pasien {

    // Identitas dasar pasien
    private String idPasien;
    private String nama;
    private KategoriPasien kategori;
    private LocalDateTime waktuDatang;

    // Kondisi khusus pasien
    private boolean lansia;
    private boolean ibuHamil;
    private boolean disabilitas;

    // Membuat data pasien baru
    public Pasien(String nama, KategoriPasien kategori,
                  boolean lansia, boolean ibuHamil, boolean disabilitas) {

        this.nama = formatNama(nama);
        this.kategori = kategori;
        this.waktuDatang = LocalDateTime.now();

        this.lansia = lansia;
        this.ibuHamil = ibuHamil;
        this.disabilitas = disabilitas;
    }

    
    // GETTER
    public String getIdPasien() {
        return idPasien;
    }

    public String getNama() {
        return nama;
    }

    public KategoriPasien getKategori() {
        return kategori;
    }

    public LocalDateTime getWaktuDatang() {
        return waktuDatang;
    }

    public boolean isLansia() {
        return lansia;
    }

    public boolean isIbuHamil() {
        return ibuHamil;
    }

    public boolean isDisabilitas() {
        return disabilitas;
    }

    
    // SETTER
    public void setIdPasien(String idPasien) {
        this.idPasien = idPasien;
    }

    public void setWaktuDatang(LocalDateTime waktuDatang) {
        this.waktuDatang = waktuDatang;
    }

    public void setKategori(KategoriPasien kategori) {
        this.kategori = kategori;
    }

    public void setNama(String nama) {
        this.nama = formatNama(nama);
    }

    public void setLansia(boolean lansia) {
        this.lansia = lansia;
    }

    public void setIbuHamil(boolean ibuHamil) {
        this.ibuHamil = ibuHamil;
    }

    public void setDisabilitas(boolean disabilitas) {
        this.disabilitas = disabilitas;
    }

    
    // HELPER
    // Merapikan penulisan nama pasien
    private String formatNama(String nama) {
        return nama.trim().toUpperCase();
    }
}