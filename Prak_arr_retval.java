package java1;
import java.util.*;
public class Prak_arr_retval {

    public static void main(String[] args) {
        int[] arr = {2, 7, 5, 19, 4, 11, 3, 27, 17, 10};

        System.out.println("Terkecil ke terbesar");
        cetak(urutKecilKeBesar(arr));

        System.out.println("Terbesar ke terkecil");
        cetak(urutBesarKeKecil(arr));
    }

    private static int[] urutKecilKeBesar(int[] acak) {
        int[] hasil = acak.clone();
        for (int i = 0; i < hasil.length - 1; i++) {
            for (int j = 0; j < hasil.length - 1 - i; j++) {
                if(hasil[j] > hasil [j+1]) {
                    int temp = hasil [j];
                    hasil [j] = hasil[j + 1];
                    hasil[j + 1] = temp;
                }
            }
        }
        return hasil;
    }
    private static int[] urutBesarKeKecil(int[] acak) {
        int[] hasil = acak.clone();
        for (int i = 0; i < hasil.length - 1; i++) {
            for (int j = 0; j < hasil.length - 1 - i; j++) {
                if(hasil[j] < hasil [j+1]) {
                    int temp = hasil [j];
                    hasil [j] = hasil[j + 1];
                    hasil[j + 1] = temp;
                }
            }
        }
        return hasil;
    }
    private static void cetak(int[] data) {
        for(int i = 0; i < data.length; i ++) {
            System.out.println("Index ke " + (i + 1) + " : " + data[i]);
        }
    }
}
