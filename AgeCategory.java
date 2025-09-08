import java.util.Scanner;

public class AgeCategory {
    public static void main(String[] data) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur kamu: ");
        int umur = input.nextInt();

        System.out.println(); // baris kosong untuk rapi

        // Validasi umur
        if (umur < 0) {
            System.out.println("Umur tidak boleh negatif!");
        } else {
            // Cek kategori umur
            if (umur < 13) {
                System.out.println("Halo " + nama + ", kamu masih anak-anak.");
            } else if (umur < 20) {
                System.out.println("Halo " + nama + ", kamu remaja.");
            } else if (umur < 60) {
                System.out.println("Halo " + nama + ", kamu dewasa.");
            } else {
                System.out.println("Halo " + nama + ", kamu lansia.");
            }
        }

        input.close();
    }
}
