package KelasTerbuka;

import java.util.Scanner;

public class UAP_7_1_26 {
        public static void main(String[] args) {

        // Deklarasi Scanner
        Scanner input = new Scanner(System.in);
        int jumlahmahasiswa = input.nextInt();
        if(jumlahmahasiswa < 0) {
            System.out.println("Jumlah mahasiswa tidak valid");
            return;
        }
        input.nextLine();
        for(int i = 1; i <= jumlahmahasiswa; i++) {
            String nama = input.nextLine();
            double nilaiTugas = input.nextDouble(); 
            double nilaiUTS = input.nextDouble(); 
            double nilaiUAS = Double.valueOf(input.nextDouble());
            input.nextLine();
            if(nilaiTugas < 0) {
                System.out.println("Nilai tidak valid");
                return;
            }
            if(nilaiUTS < 0) {
                System.out.println("Nilai tidak valid");
                return;
            }
            if(nilaiUAS < 0) {
                System.out.println("Nilai tidak valid");
                return;
            }
             
            double nilaiakhir = hitungNilaiAkhir(nilaiTugas, nilaiUTS, nilaiUAS);  
            char nilaiHuruf = tentukanNilaiHuruf(nilaiakhir);
            String status = tentukanStatus(nilaiakhir);  
            tampilkanHasil(i, jumlahmahasiswa, nama, nilaiakhir, nilaiHuruf, status);
        }
        // TODO: Input jumlah mahasiswa

        // TODO: Lakukan perulangan sebanyak jumlah mahasiswa

        // TODO: Input nama dan nilai mahasiswa

        // TODO: Panggil method hitungNilaiAkhir()

        // TODO: Panggil method tentukanNilaiHuruf()

        // TODO: Panggil method tentukanStatus()

        // TODO: Panggil method tampilkanHasil()

    }

    // Method untuk menghitung nilai akhir
    public static double hitungNilaiAkhir(double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        
        return (0.30 * nilaiTugas) + (0.30 * nilaiUTS) + (0.40 * nilaiUAS);
    }

    // Method untuk menentukan nilai huruf
    public static char tentukanNilaiHuruf(double nilaiAkhir) {
        if(nilaiAkhir > 85) {
            return 'A';
        }
        if(nilaiAkhir > 75) {
            return 'B';
        }
        if(nilaiAkhir > 65) {
            return 'C';
        }
        if(nilaiAkhir > 50) {
            return 'D';
        } else {
            return 'E';
        }
        
    }

    // Method untuk menentukan status kelulusan
    public static String tentukanStatus(double nilaiAkhir) {

        if(nilaiAkhir < 65.00) {
            return "TIDAK LULUS";
        }

        return "LULUS";
    }

    // Method untuk menampilkan hasil mahasiswa
    public static void tampilkanHasil(int i, int jumlahmahasiswa, String nama, double nilaiAkhir, char nilaiHuruf, String status) {
        System.out.println("Mahasiswa " + i);
        System.out.println("Nama         : " + nama);
        System.out.printf("Nilai Akhir  : %.2f%n", nilaiAkhir);
        System.out.println("Nilai Huruf  : " + nilaiHuruf);
        System.out.println("Status       : " + status);
        System.out.println();
    
    }
}
