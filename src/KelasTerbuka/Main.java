package KelasTerbuka;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //void artinya hampa
        Scanner in =  new Scanner(System.in);

        System.out.println("Masukkan sisi : ");
        int sisi = in.nextInt();
        int hasil = rumus(sisi);
        System.out.println("Maka hasilnya adalah: " + hasil);


        System.out.println(simple());

        fungsiVoid("apa pun");

    }

    private static int rumus(int sisi) {
        return sisi * sisi;
    }
    //fungsi atau method tanpa kembalian

    private static void fungsiVoid(String input) {
        System.out.println(input);
    }
    //fungsi atau method dengan kembalian
    //sehingga menggunakan return untuk mengembalikan nilainya (10.5f)

    private static float simple() {
      return 10.5f;
    }

    public static String title(String nama) {
        return  "HIDUP " +  nama;
    }
}
