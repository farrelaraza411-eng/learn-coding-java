package java1;
import java.util.Arrays;

public class belajararray {
    //tipedata[] nama = {     };
    //array adalah kumpulan data primitif yg dijadikan satu, syaratnya tipe data harus sama semua
    //contoh --> int[] arrayAngka = {2, 3, 4}
    //contoh --> int a = arrayAngka[0] >> maka yg dipanggil adalah angka 2.
    //contoh --> arrayAngka[1] = 10; >> maka berubah dari {2, 3, 4} menjadi {2, 10, 4}
    public static void main(String[] args) {
        //assignment
        System.out.println("Assignment Array");
        //          index ke  0  1  2  3
        //                    |  |  |  |
        int[] arrayinteger = {1, 2, 3, 4};
        arrayinteger[0] = 12; //ini ngubah index ke 0 yg tadinya 1 jadi 12
        System.out.println(arrayinteger[0]);
        System.out.println(arrayinteger[1]);
        System.out.println(arrayinteger[2]);
        System.out.println(arrayinteger[3]);

        System.out.println(Arrays.toString(arrayinteger));

        //deklarasi
        //tipedata[] nama = new int[jumlaharray];
        System.out.println("Deklarasi array");
        float[] arrayFloat = new float[5];
        arrayFloat[3] = 20;
        arrayFloat[4 ] = 20;
        System.out.println(arrayFloat[0]);
        System.out.println(arrayFloat[1]);
        System.out.println(arrayFloat[2]);
        System.out.println(arrayFloat[3]);
        System.out.println(arrayFloat[4]);

        System.out.println(Arrays.toString(arrayFloat));


    }
}
