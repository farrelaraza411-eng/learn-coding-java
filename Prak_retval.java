package java1;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
public class Prak_retval {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Program Pendataan Mahasiswa");
        System.out.println();
        String nim1, nama1, nim2, nama2, jur1, jur2, tgl1, tgl2;
        System.out.println("Masukkan NIM Mahasiswa 1 : ");
        nim1 = in.nextLine();
        System.out.println("Masukkan Nama Mahasiswa 1 : ");
        nama1 = in.nextLine();
        System.out.println("Masukkan Jurusan Mahasiswa 1 : ");
        jur1 = in.nextLine();
        System.out.println("Masukkan Tanggal lahir Mahasiswa 1 : ");
        tgl1 = in.nextLine();
        System.out.println("Masukkan NIM Mahasiswa 2 : ");
        nim2 = in.nextLine();
        System.out.println("Masukkan nama Mahasiswa 2 : ");
        nama2 = in.nextLine();
        System.out.println("Masukkan Jurusan Mahasiswa 2 : ");
        jur2 = in.nextLine();
        System.out.println("Masukkan Tanggal lahir Mahasiswa 2 : ");
        tgl2 = in.nextLine();
        System.out.println("Data Mahasiswa : ");
        System.out.println(showData(nim1, nama1, jur1, tgl1));
        System.out.println(showData(nim2, nama2, jur2, tgl2));
    }

    public static int hitungUmur(String tglLahir) {
        LocalDate lahir = LocalDate.parse(tglLahir);
        return Period.between(lahir, LocalDate.now()).getYears();
    }
    public static String tentukanStatus(int umur) {
        if (umur >= 20) {
            return "Adult";
        } else {
            return "teen";
        }
    }

    public static String showData(String nim, String nama, String jurusan, String tgl) {
        int umur = hitungUmur(tgl);
        String show = "\nnim :  \n" + nim + "\nnama : \n" + nama + "\nJurusan : \n" + jurusan + "\nTanggal Lahir : \n" + tgl + "\nUmur : \n" + umur + "\nStatus : \n" + tentukanStatus(umur);
        return show;
    }
}
