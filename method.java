package java1;
import java.util.Scanner;
public class method {
    public static void main(String[] args){
        //y = (x + 2) * x
        Scanner in = new Scanner(System.in);
        int y,x,f;
        System.out.println("Masukkan nilai x : ");
        x = in.nextInt();
        f = hitung(x);
        System.out.println("Masukkan nilai y : ");
        y = in.nextInt();
        f = hitung(y);
        System.out.println(hitung(x));
        System.out.println(hitung(y));
    }

    private static int hitung(int input) {
        int hasil;
        hasil = input * input;
        return hasil;
    }
}
