package java1;
import java.util.Scanner;
public class MainMobil {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Mobil m = new Mobil();

        System.out.println("Masukkan nomor plat : ");
        m.setNoPlat(in.nextLine());
        System.out.println("Masukkan warna : ");
        m.setWarna(in.nextLine());
        System.out.println("Masukkan manufaktur : ");
        m.setManufaktur(in.nextLine());
        System.out.println("Masukkan kecepatan (km/h) : ");
        m.setKecepatan(in.nextInt());
        System.out.println("Masukkan waktu (jam) : ");
        m.setWaktu(in.nextDouble());

        System.out.println("--------------");
        m.displayMessage();
        in.close();
    }
}
