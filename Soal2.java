package java1;
import java.util.Scanner;
public class Soal2 {
    public static void main(String[] args) {
        Scanner Soal2 = new Scanner(System.in);
        int kwhawal, kwhakhir;
        double beban, ppj, tarif, tarif2, ppj2, total;
        String nama, kelurahan;
        System.out.println("Masukkan Nama: ");
        nama = Soal2.nextLine();
        System.out.println("Masukkan Kelurahan: ");
        kelurahan = Soal2.nextLine();
        System.out.println("Masukkan posisi awal Kwh meter: ");
        kwhawal = Soal2.nextInt();
        System.out.println("Masukkan posisi akhir Kwh meter: ");
        kwhakhir = Soal2.nextInt();
        System.out.println("Masukkan biaya beban saat ini: ");
        beban = Soal2.nextInt();
        System.out.println("Masukkan PPJ: ");
        ppj = Soal2.nextInt();
        tarif = kwhakhir - kwhawal;
        tarif2 = beban * tarif;
        ppj2 = (ppj/100) * tarif2;
        total = tarif2+ ppj2;
        System.out.println("======PLN JAWA======");
        System.out.println("Nama: " + nama);
        System.out.println("Kelurahan: " + kelurahan);
        System.out.println("Pemakaian Bulan ini: " + tarif);
        System.out.println("Tarif Listrik: " + tarif2);
        System.out.println("PPJ 10%: " + ppj2);
        System.out.println("Total Bayar: " + total);
        System.out.println("=====================");
    }
}
