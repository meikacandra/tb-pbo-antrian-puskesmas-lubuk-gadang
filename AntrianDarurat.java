/**
 * AntrianDarurat
 * Untuk pasien dengan kondisi darurat
 */
public class AntrianDarurat extends Antrian {

    // Constructor
    public AntrianDarurat(Pasien pasien, String kodeAntrian) {
        super(pasien, kodeAntrian); // panggil constructor parent
    }

    // Prioritas tertinggi
    @Override
    public int getPrioritas() {
        return 1;
    }

    // Jenis antrian
    @Override
    public String getJenisAntrian() {
        return "Darurat";
    }
}