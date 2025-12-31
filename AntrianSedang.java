/**
 * AntrianSedang
 * Untuk pasien dengan kondisi sedang
 */
public class AntrianSedang extends Antrian {

    // Constructor
    public AntrianSedang(Pasien pasien, String kodeAntrian) {
        super(pasien, kodeAntrian); // panggil constructor parent
    }

    // Prioritas di bawah darurat dan berat
    @Override
    public int getPrioritas() {
        return 3;
    }

    // Jenis antrian
    @Override
    public String getJenisAntrian() {
        return "Sedang";
    }
}