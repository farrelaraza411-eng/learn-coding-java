package KelasTerbuka;
import java.util.Scanner;

public class faktorial {
    static int faktorial(int n) {
        if(n <= 1) {
            return 1;
        }
        return n * faktorial(n-1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan nilai n: ");
        int n = in.nextInt();
        System.out.println(faktorial(n));
    }
}
