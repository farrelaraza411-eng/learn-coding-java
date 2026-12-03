package KelasTerbuka;
import java.util.Scanner;
public class RumusApps {
    public static void main(String []args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan panjang = ");
        int panjang = in.nextInt();
        System.out.print("Masukkan lebar = ");
        int lebar = in.nextInt();

        System.out.print("Masukkan jari-jari = ");
        double jari2 = in.nextDouble();
        in.nextLine();

        System.out.print("Masukkan nama 1 = ");
        String nama1 = in.nextLine();
        System.out.print("Masukkan nama 2 = ");
        String nama2 = in.nextLine();
        System.out.print("Masukkan nama 3 = ");
        String nama3 = in.nextLine();

        String title1 = Main.title(nama1);
        String title2 = Main.title(nama2);
        String title3 = Main.title(nama3);

        int luasPersegiPanjang = MainRumus.LuasPersegiPanjang(panjang, lebar);
        int KelilingPersegiPanjang = MainRumus.KelilingPersegiPanjang(panjang, lebar);
        double KelilingLingkaran = MainRumus.KelilingLingkaran(jari2);
        double LuasLingkaran = MainRumus.LuasLingkaran(jari2);

        System.out.println("Luas Persegi Panjang = " + luasPersegiPanjang);
        System.out.println("Keliling Persegi Panjang = " + KelilingPersegiPanjang);
        System.out.println("Keliling Lingkaran = " + KelilingLingkaran);
        System.out.println("Luas Lingkaran = " + LuasLingkaran);
        System.out.println( title1);
        System.out.println( title2);
        System.out.println( title3);
    }
}
