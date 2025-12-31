/**
 * AntrianRingan
 * Kelas untuk pasien dengan kondisi ringan
 */
public class AntrianRingan extends Antrian {

    // Constructor
    public AntrianRingan(Pasien pasien, String kodeAntrian) {
        super(pasien, kodeAntrian); // memanggil constructor Antrian
    }

    // Prioritas paling rendah
    @Override
    public int getPrioritas() {
        return 4;
    }

    // Jenis antrian
    @Override
    public String getJenisAntrian() {
        return "Ringan";
    }
}
