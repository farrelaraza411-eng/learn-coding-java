package KelasTerbuka;
import java.util.Scanner;
public class fibonaci {
    static int fib(int n) {
        if(n <= 1) {
            return n;
        }
        return fib(n-1) + fib(n-2);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan angka : ");
        int angka = in.nextInt();
        for(int i = 0; i < angka; i++) {
            System.out.println(fib(i) + " ");
        }
    }

}
