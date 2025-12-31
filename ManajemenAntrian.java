import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ManajemenAntrian implements AntrianService {

    // Antrian dipisahkan berdasarkan tingkat kondisi pasien
    private Queue<Antrian> antrianDarurat = new LinkedList<>();
    private Queue<Antrian> antrianBerat   = new LinkedList<>();
    private Queue<Antrian> antrianSedang  = new LinkedList<>();
    private Queue<Antrian> antrianRingan  = new LinkedList<>();

    // Batas waktu tunggu pasien ringan sebelum diprioritaskan
    private final int PROMOSI_RINGAN_MENIT = 90;

    // Menambahkan pasien ke antrian sesuai kategori
    @Override
    public void tambahAntrian(Antrian antrian) {
        switch (antrian.getJenisAntrian().toLowerCase()) {
            case "darurat":
                antrianDarurat.add(antrian);
                break;
            case "berat":
                antrianBerat.add(antrian);
                break;
            case "sedang":
                antrianSedang.add(antrian);
                break;
            case "ringan":
                antrianRingan.add(antrian);
                break;
            default:
                System.out.println("Jenis antrian tidak dikenali.");
        }
    }

    // Mengambil pasien berikutnya berdasarkan prioritas
    @Override
    public Antrian ambilPasienBerikutnya() {

        if (!antrianDarurat.isEmpty()) {
            return antrianDarurat.poll();
        }

        if (!antrianBerat.isEmpty()) {
            return antrianBerat.poll();
        }

        if (!antrianSedang.isEmpty()) {
            return antrianSedang.poll();
        }

        // Pasien ringan bisa naik prioritas jika terlalu lama menunggu
        if (!antrianRingan.isEmpty()) {
            Antrian ringan = antrianRingan.peek();

            if (ringan.hitungWaktuTunggu() > PROMOSI_RINGAN_MENIT) {
                antrianRingan.poll();
                System.out.println(
                    "Pasien ringan dipromosikan ke antrian sedang: "
                    + ringan.getPasien().getNama()
                );
                antrianSedang.add(ringan);
                return antrianSedang.poll();
            }

            return antrianRingan.poll();
        }

        return null;
    }

    // Menghitung jumlah total pasien yang masih menunggu
    public int totalPasienMenunggu() {
        return antrianDarurat.size()
             + antrianBerat.size()
             + antrianSedang.size()
             + antrianRingan.size();
    }

    // Menampilkan urutan pasien berdasarkan skor prioritas
    public void tampilkanUrutanPrioritas() {

        List<Antrian> semuaAntrian = new ArrayList<>();

        // Gabungkan semua antrian tanpa mengubah isi queue
        semuaAntrian.addAll(antrianDarurat);
        semuaAntrian.addAll(antrianBerat);
        semuaAntrian.addAll(antrianSedang);
        semuaAntrian.addAll(antrianRingan);

        if (semuaAntrian.isEmpty()) {
            System.out.println("\nTidak ada pasien dalam antrian.");
            return;
        }

        // Urutkan dari prioritas tertinggi ke terendah
        semuaAntrian.sort(
            Comparator.comparingInt(Antrian::hitungSkorPrioritas).reversed()
        );

        System.out.println("\n=== URUTAN PRIORITAS PASIEN ===");

        int urutan = 1;
        for (Antrian a : semuaAntrian) {
            System.out.println(
                urutan + ". " +
                a.getKodeAntrian() + " | " +
                a.getPasien().getNama() + " | " +
                a.getJenisAntrian() + " | Skor: " +
                a.hitungSkorPrioritas()
            );
            urutan++;
        }
    }

    // Menghapus pasien dari antrian berdasarkan ID
    public boolean hapusPasienDariAntrian(String idPasien) {
        return antrianDarurat.removeIf(a -> a.getPasien().getIdPasien().equals(idPasien))
            || antrianBerat.removeIf(a -> a.getPasien().getIdPasien().equals(idPasien))
            || antrianSedang.removeIf(a -> a.getPasien().getIdPasien().equals(idPasien))
            || antrianRingan.removeIf(a -> a.getPasien().getIdPasien().equals(idPasien));
    }

    // Menampilkan ringkasan kondisi antrian saat ini
    public void tampilkanStatistikAntrian() {

        int totalDarurat = antrianDarurat.size();
        int totalBerat   = antrianBerat.size();
        int totalSedang  = antrianSedang.size();
        int totalRingan  = antrianRingan.size();

        int totalPasien = totalDarurat + totalBerat + totalSedang + totalRingan;

        long totalWaktuTunggu = 0;
        int totalHitung = 0;

        int lansia = 0;
        int ibuHamil = 0;
        int disabilitas = 0;

        @SuppressWarnings("unchecked")
        Queue<Antrian>[] semuaQueue = new Queue[]{
            antrianDarurat, antrianBerat, antrianSedang, antrianRingan
        };

        for (Queue<Antrian> q : semuaQueue) {
            for (Antrian a : q) {
                totalWaktuTunggu += a.hitungWaktuTunggu();
                totalHitung++;

                if (a.getPasien().isLansia()) lansia++;
                if (a.getPasien().isIbuHamil()) ibuHamil++;
                if (a.getPasien().isDisabilitas()) disabilitas++;
            }
        }

        double rataRata =
                (totalHitung == 0) ? 0 : (double) totalWaktuTunggu / totalHitung;

        System.out.println("\n===== STATISTIK ANTRIAN =====");
        System.out.println("Total Pasien : " + totalPasien);
        System.out.println("Darurat     : " + totalDarurat);
        System.out.println("Berat       : " + totalBerat);
        System.out.println("Sedang      : " + totalSedang);
        System.out.println("Ringan      : " + totalRingan);
        System.out.println("--------------------------------");
        System.out.println("Rata-rata waktu tunggu : "
                + String.format("%.2f", rataRata) + " menit");
        System.out.println("--------------------------------");
        System.out.println("Lansia      : " + lansia);
        System.out.println("Ibu Hamil   : " + ibuHamil);
        System.out.println("Disabilitas : " + disabilitas);
        System.out.println("================================");
    }
}