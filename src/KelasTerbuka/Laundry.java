package KelasTerbuka;
import java.util.Scanner;
public class Laundry {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String nama = in.nextLine();
        int kode = in.nextInt();
        int berat = in.nextInt();
        int biayaawal = hitungBiaya(kode, berat);
        int diskon = hitungDiskon(biayaawal, berat);
        int totalbayar = biayaawal - diskon;
        String Kategori = tentukanKategori(totalbayar);
        String Layanan = namaLayanan(kode);
        print( nama,  Layanan,  berat,  biayaawal,  diskon,  totalbayar,  Kategori);

    }
    static int hitungBiaya(int kode, int berat) {
        switch(kode) {
            case 1:
                return berat *6000;
            case 2:
                return berat * 8000;
            case 3:
                return berat * 12000;
            default:
                return 0;
        }
    }
    static int hitungDiskon( int totalbiaya, int berat) {
        if(berat >= 5) {
            return  totalbiaya * 10/100;
        }
        return 0;
    }

    static String tentukanKategori(int totalbiaya) {
        if(totalbiaya < 30000) {
            return "Hemat";
        } else if(totalbiaya < 70000) {
            return "Standar";
        } else {
            return "premium";
        }
    }

    static String namaLayanan(int kode) {
        switch(kode) {
            case 1:
                return "Cuci Kering";
            case 2:
                return "Cuci Setrika";
            case 3:
                return "Express";
            default:
                return "Tidak Valid";
        }
    }

    static void print(String nama, String Layanan, int berat, int biayaawal, int diskon, int totalbayar, String Kategori) {
        System.out.println("Nama : " + nama);
        System.out.println("Layanan : " + Layanan);
        System.out.println("Berat : " + berat);
        System.out.println("Biaya Awal : " + biayaawal);
        System.out.println("Diskon : " + diskon);
        System.out.println("Total Bayar : " + totalbayar);
        System.out.println("Kategori : " + Kategori);
    }

}
