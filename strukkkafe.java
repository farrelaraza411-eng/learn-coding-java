package java1;
import java.util.Scanner;
public class strukkkafe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hargacup, jumlahcup, pajak,subtotal, pajak10, total;
        pajak = 10;
        hargacup = 18000;
        String nama;
        System.out.println("masukkan nama pelanggan: ");
        nama = input.nextLine();
        System.out.println("masukkan jumlah cup: ");
        jumlahcup = input.nextInt();
        subtotal = hargacup * jumlahcup;
        pajak10 = subtotal * pajak/100;
        total = subtotal + pajak10;
        System.out.println("==========STRUK===========");
        System.out.println("Nama      : " + nama);
        System.out.println("Subtotal  : " + subtotal);
        System.out.println("Pajak 10% : " + pajak10 );
        System.out.println("Total     : " + total);
        System.out.println("==========================");




    }
}
