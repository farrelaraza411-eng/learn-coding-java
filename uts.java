package java1;
import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class uts {
        public static void main(String[] args) {
                Scanner input = new Scanner (System.in);
                System.out.print("Masukkan harga barang(masukkan 0 jika selesai) : ");
                int harga = input.nextInt();
                int total = 0;

                while(harga != 0) {
                        harga++;
                        System.out.print("Masukkan harga barang(masukkan 0 jika selesai) : ");
                        harga = input.nextInt();
                        total += harga;
                }
                System.out.println("total belanja pelanggan adalah : " + total );
        }
}
