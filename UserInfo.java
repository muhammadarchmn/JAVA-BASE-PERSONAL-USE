import java.util.Scanner;

public class UserInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  // buat input dari keyboard

        System.out.print("Masukkan nama kamu: ");
        String nama = input.nextLine();  // baca input teks

        System.out.print("Masukkan umur kamu: ");
        int umur = input.nextInt();  // baca input angka

        System.out.println("Halo, " + nama + "! Umur kamu " + umur + " tahun.");
        
        input.close();  // tutup Scanner
    }
}
