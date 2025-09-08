import java.util.ArrayList;
import java.util.Scanner;

// Class Buku
class Buku {
    String judul;
    String penulis;

    public Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void tampil() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis);
    }

    public boolean cocokDengan(String keyword) {
        return judul.toLowerCase().contains(keyword.toLowerCase()) ||
               penulis.toLowerCase().contains(keyword.toLowerCase());
    }
}

// Class utama
public class Perpustakaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Buku> koleksi = new ArrayList<>();
        boolean jalanTerus = true;

        while (jalanTerus) {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Lihat Semua Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            int pilihan = input.nextInt();
            input.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan judul buku: ");
                    String judul = input.nextLine();
                    System.out.print("Masukkan nama penulis: ");
                    String penulis = input.nextLine();
                    koleksi.add(new Buku(judul, penulis));
                    System.out.println("Buku berhasil ditambahkan.");
                    break;

                case 2:
                    if (koleksi.isEmpty()) {
                        System.out.println("Belum ada buku.");
                    } else {
                        System.out.println("Daftar Buku:");
                        for (int i = 0; i < koleksi.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            koleksi.get(i).tampil();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan kata kunci pencarian: ");
                    String keyword = input.nextLine();
                    boolean ditemukan = false;
                    for (Buku b : koleksi) {
                        if (b.cocokDengan(keyword)) {
                            b.tampil();
                            ditemukan = true;
                        }
                    }
                    if (!ditemukan) {
                        System.out.println("Tidak ditemukan buku yang cocok.");
                    }
                    break;

                case 4:
                    if (koleksi.isEmpty()) {
                        System.out.println("Tidak ada buku untuk dihapus.");
                    } else {
                        System.out.println("Daftar Buku:");
                        for (int i = 0; i < koleksi.size(); i++) {
                            System.out.println((i + 1) + ". " + koleksi.get(i).judul);
                        }
                        System.out.print("Masukkan nomor buku yang ingin dihapus: ");
                        int hapusIndex = input.nextInt();
                        input.nextLine(); // buang newline
                        if (hapusIndex >= 1 && hapusIndex <= koleksi.size()) {
                            Buku dihapus = koleksi.remove(hapusIndex - 1);
                            System.out.println("Buku \"" + dihapus.judul + "\" telah dihapus.");
                        } else {
                            System.out.println("Nomor tidak valid.");
                        }
                    }
                    break;

                case 5:
                    jalanTerus = false;
                    System.out.println("Terima kasih telah menggunakan sistem perpustakaan.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }
}
