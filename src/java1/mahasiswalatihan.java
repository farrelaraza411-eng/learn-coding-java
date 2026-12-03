package java1;
import java.util.Scanner;
public class mahasiswalatihan {
    public static void main(String []args) {
        Scanner in = new Scanner(System.in);
        Datamahasiswa m = new Datamahasiswa();
        
        System.out.print("Masukkan nama: ");
        String nama = in.nextLine();
        m.setNama(nama);
        
        System.out.print("Masukkan nilai:");
        int nilai = in.nextInt();
        m.setNilai(nilai);

        System.out.println("Nama : " + m.getNama());
        System.out.println("Nilai : " + m.getNilai());
        
        in.close();
    }
}

class Datamahasiswa {
    private String nama;
    private int nilai;
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setNilai(int nilai) {
        if(nilai >= 0 && nilai <= 100) {
            this.nilai = nilai;
        } else {
            System.out.println("Nilai yang dimasukkan harus antara 0 sampai 100!");
        }
    }
    public String getNama() {
        return nama;
    }
    public int getNilai() {
        return nilai;
    }
}
