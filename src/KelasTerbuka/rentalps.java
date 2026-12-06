package KelasTerbuka;
import java.util.Scanner;
public class rentalps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int jumlahorang = in.nextInt();
        int pendapatan = 0;
        for(int i = 1; i <= jumlahorang; i++) {
            in.nextLine();
            String nama = in.nextLine();
            int  kode = in.nextInt();
            int jam = in.nextInt();
            String konsol = namaKonsol(kode);
            int hargaawal = hitungBiaya(kode, jam);
            int totalawal = hitungBiaya(kode, jam) - hitungPotongan(jam);
            pendapatan += totalawal;
            tampil(nama, konsol, pendapatan, totalawal);
        }
        System.out.print("Total Pendapatan: " + pendapatan);
    }

    static String namaKonsol(int kode) {
        switch(kode) {
            case 1:
                return "PS3";
            case 2:
                return "PS4";
            case 3:
                return "PS5";
            default:
                return "Hasil Tidak Valid";
        }
    }

    static int hitungBiaya(int kode, int jam) {
        switch(kode) {
            case 1:
                return jam * 5000;
            case 2:
                return jam * 8000;
            case 3:
                return jam * 15000;
            default:
                return 0;
        }
    }
    static int hitungPotongan(int jam) {
        if(jam >= 4) {
            return 5000;
        } else {
            return 0;
        }
    }
    static void tampil(String nama, String konsol, int pendapatan, int totalawal) {
        System.out.println(nama + " - " + konsol + " - " + totalawal);
    }

}
