package KelasTerbuka;

import java.util.Scanner;

public class Solution {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int jumlahkendaraan = in.nextInt();
        in.nextLine();
        for(int i = 1; i <= jumlahkendaraan; i++) {
            String nama = in.nextLine();
            int jeniskendaraan = in.nextInt();
            int lamaParkir = in.nextInt();
            if(in.hasNextLine()) {
                in.nextLine();
            }
            long tarif = hitungTarif(jeniskendaraan);
            long totalBiaya = tarif * lamaParkir;
            long diskon = hitungDiskon(totalBiaya, lamaParkir);
            long totalBayar = totalBiaya - diskon;
            String Kategori= tentukanKategori(totalBayar);
            String namaKendaraan= namaKendaraan(jeniskendaraan);
            tampilkanHasil(i, nama,  namaKendaraan,  lamaParkir,  totalBiaya, diskon, totalBayar,  Kategori);
             if(i < jumlahkendaraan) {
            System.out.println();
            }   
        }
        
    }
    static long hitungTarif(int jeniskendaraan) {
        switch(jeniskendaraan) {
            case 1:
            return   2000;
            case 2:
            return   5000;
            case 3:
            return   8000;
            default:
            return 0;
        }
    }
    
    static long hitungDiskon(long totalBiaya, int lamaParkir) {
        if(lamaParkir >= 5) {
            return totalBiaya * 10/100;
        } else {
                 return 0;    
        }
    }
    static String tentukanKategori(long totalBayar) {
        if(totalBayar < 20000) {
            return "Parkir Murah";
        }
        else if(totalBayar < 50000) {
            return "Parkir Menengah";
        }
        else {
            return "Parkir Tinggi";
        }
    }
    static String namaKendaraan(int jeniskendaraan) {
        switch(jeniskendaraan) {
            case 1:
            return "Motor";
            case 2:
            return "Mobil";
            case 3:
            return "Truk";
            default:
            return "Tidak Valid";
        }
    }
    static void tampilkanHasil(int nomor, String nama, String namaKendaraan, int lamaParkir, long totalBiaya,long diskon, long totalBayar, String Kategori) {
        
        System.out.println("Kendaraan " + nomor);
        System.out.println("Nama Pemilik   : " + nama);
        System.out.println("Jenis Kendaraan: " + namaKendaraan);
        System.out.println("Lama Parkir    : " + lamaParkir + " jam");
        System.out.println("Biaya Awal     : " + "Rp" + totalBiaya);
        System.out.println("Diskon         : " + "Rp" + diskon);
        System.out.println("Total Bayar    : " + "Rp" + totalBayar);
        System.out.println("Kategori       : " + Kategori);
    }

}
