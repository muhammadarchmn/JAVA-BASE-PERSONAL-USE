import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean jalanTerus = true;

        while (jalanTerus) {
            System.out.println("=== Kalkulator Sederhana ===");
            System.out.println("1. Tambah");
            System.out.println("2. Kurang");
            System.out.println("3. Kali");
            System.out.println("4. Bagi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            int pilihan = input.nextInt();

            if (pilihan == 5) {
                System.out.println("Terima kasih, program selesai.");
                jalanTerus = false;
            } else {
                System.out.print("Masukkan angka pertama: ");
                double angka1 = input.nextDouble();

                System.out.print("Masukkan angka kedua: ");
                double angka2 = input.nextDouble();

                switch (pilihan) {
                    case 1:
                        System.out.println("Hasil: " + tambah(angka1, angka2));
                        break;
                    case 2:
                        System.out.println("Hasil: " + kurang(angka1, angka2));
                        break;
                    case 3:
                        System.out.println("Hasil: " + kali(angka1, angka2));
                        break;
                    case 4:
                        if (angka2 == 0) {
                            System.out.println("Error: Tidak bisa dibagi 0.");
                        } else {
                            System.out.println("Hasil: " + bagi(angka1, angka2));
                        }
                        break;
                    default:
                        System.out.println("Menu tidak valid!");
                }
            }

            System.out.println(); // baris kosong biar rapi
        }

        input.close();
    }

    // Method tambahan
    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        return a / b;
    }
}
