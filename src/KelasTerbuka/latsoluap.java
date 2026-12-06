package KelasTerbuka;
import java.util.Scanner;
public class latsoluap {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int kodeLayanan = in.nextInt();
        int beratPaket = in.nextInt();
        if(kodeLayanan < 1 || kodeLayanan > 3) {
            System.out.println("Kode Layanan Tidak Valid");
            return;
        }
        String namaLayanan = getNamaLayanan(kodeLayanan);
        int ongkirDasar = hitungOngkirDasar(kodeLayanan, beratPaket);
        int biayaPacking = hitungBiayaPacking(beratPaket);
        int diskon = hitungDiskon(beratPaket);
        cetakStruk( namaLayanan,  beratPaket,  ongkirDasar,  biayaPacking,  diskon);

    }
    static String getNamaLayanan(int kodeLayanan) {
        switch(kodeLayanan) {
                case 1:
                    return "Ekonomi";

                case 2:
                    return "Reguler";

                case 3:
                    return "Ekspres";

                default:
                    return " ";
            }
        }
    static int hitungOngkirDasar(int kodeLayanan, int beratPaket) {
            switch(kodeLayanan) {
                case 1:
                    return beratPaket * 10000;
                case 2:
                    return beratPaket * 18000;
                case 3:
                    return beratPaket * 30000;
                default:
                    return 0;
            }
            
        }
    static int hitungBiayaPacking(int beratPaket) {
        if(beratPaket > 10) {
            return 25000;
        }
        return 0;
    }
    static int hitungDiskon(int beratPaket) {
        if(beratPaket <= 2) {
            return 5000;
        }
        return 0;
    }
    static void cetakStruk(String namaLayanan, int beratPaket, int ongkirDasar, int biayaPacking, int diskon) {
        System.out.println("Jenis layanan : " + namaLayanan);
        System.out.println("Berat Paket : " + beratPaket);
        System.out.println("Ongkir Dasar : " + ongkirDasar);
        System.out.println("Biaya Packing : " + biayaPacking);
        System.out.println("Diskon : " + diskon);
        System.out.println("TOTAL ONGKIR : " + (ongkirDasar + biayaPacking + diskon));
    }


}
