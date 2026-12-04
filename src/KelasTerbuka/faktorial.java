package KelasTerbuka;
import java.util.Scanner;

public class faktorial {
    static int jumlah(int n) {
        if(n == 1) {
            return 1;
        }
        return n * jumlah(n-1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan nilai n: ");
        int n = in.nextInt();
        System.out.println(jumlah(n));
    }

}
