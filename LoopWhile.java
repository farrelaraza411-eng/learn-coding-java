package java1;
import java.util.Scanner;
public class LoopWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;
        System.out.println("masukkan harga barang(masukkan 0 jika selesai) : ");
        int harga = input.nextInt();

        while(harga != 0) {
            total += harga;
            System.out.println("masukkan harga barang(masukkan 0 jika selesai) : ");
            harga = input.nextInt();
        }
        System.out.println("total barang adalah: " + total);
    }
}

