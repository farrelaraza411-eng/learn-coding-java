package java1;
import java.util.Scanner;

public class luaspersegimethod {
    static int Luaspersegiclaude(int sisi) {
        return sisi * sisi;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan sisi: ");
        int sisi = Integer.valueOf(in.nextLine());
        System.out.print("Hasil: ");
        int hasil = Luaspersegiclaude(sisi);
        System.out.println(hasil);
    }
}
