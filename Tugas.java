import java.util.ArrayList;
import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarTugas = new ArrayList<>();
        boolean jalanTerus = true;

        while (jalanTerus) {
            System.out.println("\n=== MENU TO-DO LIST ===");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Tandai Tugas Selesai (hapus)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();
            input.nextLine(); // Buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Tulis nama tugas: ");
                    String tugasBaru = input.nextLine();
                    daftarTugas.add(tugasBaru);
                    System.out.println("Tugas ditambahkan!");
                    break;

                case 2:
                    if (daftarTugas.isEmpty()) {
                        System.out.println("Tidak ada tugas saat ini.");
                    } else {
                        System.out.println("Daftar Tugas:");
                        for (int i = 0; i < daftarTugas.size(); i++) {
                            System.out.println((i + 1) + ". " + daftarTugas.get(i));
                        }
                    }
                    break;

                case 3:
                    if (daftarTugas.isEmpty()) {
                        System.out.println("Tidak ada tugas untuk dihapus.");
                    } else {
                        System.out.println("Tugas yang sedang ada:");
                        for (int i = 0; i < daftarTugas.size(); i++) {
                            System.out.println((i + 1) + ". " + daftarTugas.get(i));
                        }

                        System.out.print("Masukkan nomor tugas yang sudah selesai: ");
                        int nomorHapus = input.nextInt();
                        input.nextLine(); // Buang newline

                        if (nomorHapus >= 1 && nomorHapus <= daftarTugas.size()) {
                            String tugasSelesai = daftarTugas.remove(nomorHapus - 1);
                            System.out.println("Tugas \"" + tugasSelesai + "\" telah dihapus.");
                        } else {
                            System.out.println("Nomor tidak valid.");
                        }
                    }
                    break;

                case 4:
                    jalanTerus = false;
                    System.out.println("Terima kasih telah menggunakan To-Do List!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}

