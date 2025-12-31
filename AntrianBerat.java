/**
 * AntrianBerat
 * Untuk pasien dengan kondisi berat
 */
public class AntrianBerat extends Antrian {

    // Constructor
    public AntrianBerat(Pasien pasien, String kodeAntrian) {
        super(pasien, kodeAntrian); // panggil constructor parent
    }

    // Prioritas di bawah darurat
    @Override
    public int getPrioritas() {
        return 2;
    }

    // Jenis antrian
    @Override
    public String getJenisAntrian() {
        return "Berat";
    }
}