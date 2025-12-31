/**
 * Interface AntrianService
 * Mengatur operasi dasar antrian
 */
public interface AntrianService {

    // Menambahkan pasien ke antrian
    void tambahAntrian(Antrian antrian);

    // Mengambil pasien berikutnya
    Antrian ambilPasienBerikutnya();
}