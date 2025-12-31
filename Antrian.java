// Import untuk waktu dan tanggal
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Class Antrian
 * Kelas induk untuk semua jenis antrian pasien
 */
public abstract class Antrian {

    // Data pasien
    protected Pasien pasien;

    // Waktu pasien masuk antrian
    protected LocalDateTime waktuMasuk;

    // Kode antrian
    protected String kodeAntrian;

    // Constructor
    public Antrian(Pasien pasien, String kodeAntrian) {
        this.pasien = pasien;
        this.kodeAntrian = kodeAntrian;
        this.waktuMasuk = LocalDateTime.now();
    }

    // Menentukan prioritas (diimplementasi subclass)
    public abstract int getPrioritas();

    // Menentukan jenis antrian
    public abstract String getJenisAntrian();

    // Menghitung waktu tunggu dalam menit
    public long hitungWaktuTunggu() {
        return java.time.Duration
                .between(waktuMasuk, LocalDateTime.now())
                .toMinutes();
    }

    // Getter
    public Pasien getPasien() {
        return pasien;
    }

    public String getKodeAntrian() {
        return kodeAntrian;
    }

    public LocalDateTime getWaktuMasuk() {
        return waktuMasuk;
    }

    // Kondisi khusus pasien
    public boolean isLansia() {
        return pasien.isLansia();
    }

    public boolean isIbuHamil() {
        return pasien.isIbuHamil();
    }

    public boolean isDisabilitas() {
        return pasien.isDisabilitas();
    }

    // Format waktu masuk
    public String getWaktuMasukFormatted() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return waktuMasuk.format(formatter);
    }

    // Menampilkan data antrian
    @Override
    public String toString() {
        return "Kode Antrian   : " + kodeAntrian + "\n" +
               "Nama Pasien    : " + pasien.getNama() + "\n" +
               "Jenis Antrian  : " + getJenisAntrian() + "\n" +
               "Waktu Masuk    : " + getWaktuMasukFormatted() + "\n" +
               "Waktu Tunggu   : " + hitungWaktuTunggu() + " menit";
    }

    // Menghitung skor prioritas
    public int hitungSkorPrioritas() {
        int skor = 0;

        switch (getJenisAntrian().toLowerCase()) {
            case "darurat": skor += 100; break;
            case "berat":   skor += 80;  break;
            case "sedang":  skor += 60;  break;
            case "ringan":  skor += 40;  break;
        }

        if (pasien.isLansia()) skor += 10;
        if (pasien.isIbuHamil()) skor += 10;
        if (pasien.isDisabilitas()) skor += 10;

        // tambahan berdasarkan lama menunggu
        skor += hitungWaktuTunggu() / 10;

        return skor;
    }
}