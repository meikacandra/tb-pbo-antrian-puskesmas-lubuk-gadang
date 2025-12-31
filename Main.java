import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        PasienDatabase pasienDB = new PasienDatabase();
        ManajemenAntrian manajemenAntrian = new ManajemenAntrian();
        Petugas petugas = new Petugas("Petugas Administrasi");

        // Muat data pasien dari database ke antrian
        for (Pasien p : pasienDB.getAllPasien()) {
            try {
                Antrian a = petugas.buatAntrian(p);
                manajemenAntrian.tambahAntrian(a);
            } catch (Exception e) {
                System.out.println("Gagal memuat pasien ke antrian: " + p.getIdPasien());
            }
        }

        while (true) {
            System.out.println("\n=======================================");
            System.out.println(" SISTEM ANTRIAN PUSKESMAS LUBUK GADANG ");
            System.out.println(" (Fair & Priority-Based Queue System) ");
            System.out.println("=======================================");
            System.out.println("1. Registrasi Pasien Baru");
            System.out.println("2. Panggil Pasien Berikutnya");
            System.out.println("3. Tampilkan Data Pasien");
            System.out.println("4. Tampilkan Urutan Prioritas Antrian");
            System.out.println("5. Perbarui Data Pasien");
            System.out.println("6. Hapus Data Pasien");
            System.out.println("7. Lihat Statistik Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = input.nextLine();

            switch (pilihan) {

                case "1":
                    try {
                        System.out.println("\n--- FORM REGISTRASI PASIEN ---");

                        System.out.print("Nama Pasien: ");
                        String nama = input.nextLine();

                        System.out.print("Kategori (DARURAT/BERAT/SEDANG/RINGAN): ");
                        KategoriPasien kategori =
                                KategoriPasien.valueOf(input.nextLine().toUpperCase());

                        System.out.print("Lansia? (y/n): ");
                        boolean lansia = input.nextLine().equalsIgnoreCase("y");

                        System.out.print("Ibu hamil? (y/n): ");
                        boolean ibuHamil = input.nextLine().equalsIgnoreCase("y");

                        System.out.print("Disabilitas? (y/n): ");
                        boolean disabilitas = input.nextLine().equalsIgnoreCase("y");

                        Pasien pasien = new Pasien(nama, kategori, lansia, ibuHamil, disabilitas);

                        if (pasienDB.insertPasien(pasien)) {
                            Antrian antrian = petugas.buatAntrian(pasien);
                            manajemenAntrian.tambahAntrian(antrian);

                            System.out.println("\nPasien berhasil diregistrasi");
                            System.out.println("ID Pasien : " + pasien.getIdPasien());
                            System.out.println("Kategori  : " + pasien.getKategori());
                        } else {
                            System.out.println("Gagal menyimpan pasien ke database");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Kategori tidak valid");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    try {
                        Antrian dipanggil = manajemenAntrian.ambilPasienBerikutnya();

                        if (dipanggil != null) {
                            System.out.println("\nPasien dipanggil:");
                            System.out.println(dipanggil);

                            try {
                                pasienDB.deletePasien(dipanggil.getPasien().getIdPasien());
                                System.out.println("Data pasien dihapus dari database");
                            } catch (Exception e) {
                                System.out.println("Gagal menghapus data pasien");
                            }

                        } else {
                            System.out.println("Tidak ada pasien dalam antrian");
                        }

                    } catch (Exception e) {
                        System.out.println("Error saat memanggil pasien: " + e.getMessage());
                    }
                    break;

                case "3":
                    System.out.println("\n--- DATA PASIEN ---");
                    for (Pasien p : pasienDB.getAllPasien()) {
                        System.out.println(
                                p.getIdPasien() + " | " +
                                p.getNama() + " | " +
                                p.getKategori()
                        );
                    }
                    break;

                case "4":
                    manajemenAntrian.tampilkanUrutanPrioritas();
                    break;

                case "5":
                    try {
                        System.out.print("\nMasukkan ID Pasien: ");
                        String id = input.nextLine();

                        Pasien pasien = pasienDB.getPasienById(id);
                        if (pasien == null) {
                            System.out.println("Pasien tidak ditemukan");
                            break;
                        }

                        System.out.print("Nama baru: ");
                        pasien.setNama(input.nextLine());

                        System.out.print("Kategori baru: ");
                        pasien.setKategori(
                                KategoriPasien.valueOf(input.nextLine().toUpperCase())
                        );

                        System.out.print("Lansia? (y/n): ");
                        pasien.setLansia(input.nextLine().equalsIgnoreCase("y"));

                        System.out.print("Ibu hamil? (y/n): ");
                        pasien.setIbuHamil(input.nextLine().equalsIgnoreCase("y"));

                        System.out.print("Disabilitas? (y/n): ");
                        pasien.setDisabilitas(input.nextLine().equalsIgnoreCase("y"));

                        if (pasienDB.updatePasien(pasien)) {
                            manajemenAntrian.hapusPasienDariAntrian(id);
                            manajemenAntrian.tambahAntrian(petugas.buatAntrian(pasien));
                            System.out.println("Data pasien berhasil diperbarui");
                        } else {
                            System.out.println("Gagal update data pasien");
                        }

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "6":
                    try {
                        System.out.print("Masukkan ID Pasien: ");
                        String id = input.nextLine();

                        manajemenAntrian.hapusPasienDariAntrian(id);

                        if (pasienDB.deletePasien(id)) {
                            System.out.println("Pasien berhasil dihapus");
                        } else {
                            System.out.println("Gagal menghapus pasien");
                        }

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "7":
                    manajemenAntrian.tampilkanStatistikAntrian();
                    break;

                case "0":
                    System.out.println("Program selesai. Terima kasih.");
                    return;

                default:
                    System.out.println("Menu tidak valid");
            }
        }
    }
}