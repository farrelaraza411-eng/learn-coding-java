package java1;
import java.util.Scanner;
public class looping1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //tampilkan angka 1-10 dengan for, while, do while
        System.out.println("masukkan nilai n: ");
        int total = 0;
        int n = in.nextInt();
        for (int i = 0; i <= n; i++ ) {
            total += i;
        }

        System.out.println(total);
    }
}
