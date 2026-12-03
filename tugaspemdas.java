package java1;
import java.util.Scanner;
public class tugaspemdas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double v, a;
        double hasil;

        System.out.println("masukkan nilai v: ");
        v = input.nextDouble();
        System.out.println("masukkan nilai a: ");
        a = input.nextDouble();

        hasil = (v * v)/(2 * a);
        System.out.println("maka hasil: " + hasil);
    }
}
