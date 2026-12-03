package java1;
import java.util.Scanner;
public class Prak_Void {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilih = 3;
        do {
            System.out.println("Program Menghitung Sederhana ");
            System.out.println("Pilih salah satu : ");
            System.out.println("1. Segitiga sembarang");
            System.out.println("2. Volume Balok");
            System.out.println("3. Keluar");
            System.out.println("Masukkan pilihan Anda : ");
            pilih = in.nextInt();
            switch(pilih) {
                case 1:
                    segi3sembar();
                    break;
                case 2:
                    volBalok();
                    break;
            }
        } while (pilih != 3);
    }

    private static void segi3sembar() {
        Scanner in = new Scanner(System.in);
        int pilih;
        System.out.println("Masukkan sisi a: ");
        double a = in.nextDouble();
        System.out.println("Masukkan siis b: ");
        double b = in.nextDouble();
        System.out.println("Masukkan sisi c: ");
        double c = in.nextDouble();

        if(a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("sisi tersebut tidak membentuk segitiga");
            return;
        }
        double keliling = a + b + c;
        double s = keliling / 2;
        double luas = Math.sqrt(s *(s - a) * (s - b * (s - c)));
        System.out.println("Luas : " + luas);
        System.out.println("Keliling : " + keliling);

    }
    private static void volBalok() {
        Scanner in = new Scanner(System.in);
        float panjang, lebar, tinggi, volume;
        System.out.println("Masukkan panjang balok : ");
        panjang = in.nextFloat();
        System.out.println("Masukkan lebar balok : ");
        lebar = in.nextFloat();
        System.out.println("Masukkan tinggi balok : ");
        tinggi = in.nextFloat();
        volume = panjang * lebar * tinggi;
        System.out.println("sisi miring adalah : " + volume);
    }
}
