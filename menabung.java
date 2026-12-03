package java1;
import java.util.Scanner;
public class menabung {
    public static void main(String[] args) {
    Scanner in = new Scanner (System.in);
        System.out.print("Masukkan target kapasitas kolam : ");
        int target = in.nextInt();
        int menit = 0;
        int isi = 0;
        while (isi < target) {
            isi += 50;
            menit++;
            System.out.println("menit ke- " + menit + " terisi: " + isi + "liter");
        }
        System.out.println("kolam penuh");
    }
}