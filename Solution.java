package java1;

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String nama = in.next();
        int harga;
        int diskonutama;
        int jumlahreguler = in.nextInt();
        int jumlahanak = in.nextInt();
        int jumlahpremium = in.nextInt();
        int jumlahekstrem = in.nextInt();
        int jumlahTiket;
        int potongan;
        int layanan;
        int rombongan;
        int totaldiskon;
        int totalakhir;
        if(jumlahreguler < 0 && jumlahreguler > 100){
            System.out.println("Jumlah tidak valid");
            return;
        }
        int hargareguler;
        hargareguler = jumlahreguler * 60000;

        if(jumlahanak < 0 || jumlahanak > 100){
            System.out.println("Jumlah tidak valid");
            return;
        }
        int hargaanak;
        hargaanak = jumlahanak * 40000;

        if(jumlahpremium < 0 || jumlahpremium > 100){
            System.out.println("Jumlah tidak valid");
            return;
        }
        int hargapremium;
        hargapremium = jumlahpremium * 150000;

        if(jumlahekstrem < 0 || jumlahekstrem > 100){
            System.out.println("Jumlah tidak valid");
            return;
        }
        int hargaekstrem;
        hargaekstrem = jumlahekstrem * 200000;

        int totaltiket = hargareguler + hargaanak + hargapremium + hargaekstrem;
        if(totaltiket > 1500000) {
            diskonutama = 200000;
        } else if(totaltiket > 900000) {
            diskonutama = 100000;
        }else if(totaltiket > 400000 ) {
            diskonutama = 40000;
        }else {
            diskonutama = 0;
        }
        jumlahTiket = jumlahreguler + jumlahanak + jumlahpremium + jumlahekstrem;
        if (jumlahTiket >= 5 || totaltiket > 700000) {
            rombongan = 50000;
        } else {
            rombongan = 0;
        }
        if(totaltiket > 1200000 || jumlahTiket > 8) {
            layanan = 25000;
        }else if(totaltiket > 600000 ) {
            layanan = 15000;
        }else {
            layanan = 0;
        }
        totaldiskon = diskonutama + rombongan;
        totalakhir = totaltiket - totaldiskon + layanan;

        System.out.println("=================================");

// Judul diawali 5 spasi
        System.out.println("     Fantasia Adventure Park");

        System.out.println("=================================");

// Formatting teks: %-21s artinya teks rata kiri dengan lebar persis 21 karakter
        System.out.printf("%-21s: %s%n", "Pengunjung", nama);
        System.out.printf("%-21s: Rp %d%n", "Tiket Reguler", hargareguler);
        System.out.printf("%-21s: Rp %d%n", "Tiket Anak", hargaanak);
        System.out.printf("%-21s: Rp %d%n", "Tiket Premium", hargapremium);
        System.out.printf("%-21s: Rp %d%n", "Tiket Wahana Ekstrem", hargaekstrem);

        System.out.println("=================================");

        System.out.printf("%-21s: Rp %d%n", "Total Tiket", totaltiket);
        System.out.printf("%-21s: Rp %d%n", "Diskon Utama", diskonutama);
        System.out.printf("%-21s: Rp %d%n", "Diskon Rombongan", rombongan);
        System.out.printf("%-21s: Rp %d%n", "Total Potongan", totaldiskon);
        System.out.printf("%-21s: Rp %d%n", "Biaya Layanan", layanan);
        System.out.printf("%-21s: Rp %d%n", "Total Pembayaran", totalakhir);

        System.out.println("=================================");
    }

}


