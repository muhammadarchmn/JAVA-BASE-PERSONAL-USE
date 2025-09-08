import java.util.ArrayList;
import java.util.Scanner;

// Class untuk menyimpan data kontak
class Kontak {
    String nama;
    String nomor;

    public Kontak(String nama, String nomor) {
        this.nama = nama;
        this.nomor = nomor;
    }

    public void tampil() {
        System.out.println("Nama: " + nama + ", Nomor: " + nomor);
    }
}

// Class utama
public class BukuKontak {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Kontak> daftarKontak = new ArrayList<>();
        boolean jalanTerus = true;

        while (jalanTerus) {
            System.out.println("\n=== MENU BUKU KONTAK ===");
            System.out.println("1. Tambah Kontak");
            System.out.println("2. Lihat Semua Kontak");
            System.out.println("3. Cari Kontak");
            System.out.println("4. Hapus Kontak");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            int pilihan = input.nextInt();
            input.nextLine();  // Buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan nomor: ");
                    String nomor = input.nextLine();
                    daftarKontak.add(new Kontak(nama, nomor));
                    System.out.println("Kontak ditambahkan!");
                    break;

                case 2:
                    if (daftarKontak.isEmpty()) {
                        System.out.println("Belum ada kontak.");
                    } else {
                        System.out.println("Daftar Kontak:");
                        for (int i = 0; i < daftarKontak.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            daftarKontak.get(i).tampil();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan nama yang dicari: ");
                    String cariNama = input.nextLine().toLowerCase();
                    boolean ditemukan = false;
                    for (Kontak k : daftarKontak) {
                        if (k.nama.toLowerCase().contains(cariNama)) {
                            k.tampil();
                            ditemukan = true;
                        }
                    }
                    if (!ditemukan) {
                        System.out.println("Kontak tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan nama kontak yang ingin dihapus: ");
                    String hapusNama = input.nextLine().toLowerCase();
                    boolean dihapus = daftarKontak.removeIf(k -> k.nama.toLowerCase().equals(hapusNama));
                    if (dihapus) {
                        System.out.println("Kontak berhasil dihapus.");
                    } else {
                        System.out.println("Kontak tidak ditemukan.");
                    }
                    break;

                case 5:
                    jalanTerus = false;
                    System.out.println("Terima kasih telah menggunakan Buku Kontak!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}
