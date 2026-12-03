package java1;
import java.util.Scanner;
public class kondisimajemuk3_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan tahun: ");
        int tahun = input.nextInt();
        if ((tahun % 4 == 0) && (tahun % 100 != 0 || tahun % 400 == 0)) {
            System.out.println("Kabisat");
        }else {
            System.out.println("Bukan kabisat");
        }
    }
}
