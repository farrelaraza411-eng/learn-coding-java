package java1;
import java.util.Scanner;
public class belajarwhile {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.print("Masukkan target tabungan: ");
        int target = in.nextInt();
        int harga = 0;
        int minggu = 0;
        while (harga < target) {
            harga += 50000;
            minggu++;
            System.out.println("Minggu ke- " + minggu + " : " + harga );
        }if (minggu == 8) {
            System.out.println("Sudah minggu 9");
        } else {
            System.out.println("Target sudah tercapai");
        }
    }
}

