package java1;
import java.util.Scanner;
public class tugaspemdas2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double x, y, jarak;
        System.out.println("masukkan nilai x = ");
        x = input.nextDouble();
        System.out.println("masukkan nilai y = ");
        y = input.nextDouble();
        jarak = Math.sqrt(x * x + y * y);
        if (jarak <= 10)
            System.out.println("titik (" + x +", " + y + ") di dalam lingkaran");
        else
            System.out.println("titik (" + x +", " + y + ") di luar lingkaran");

        System.out.println("jarak: " + jarak);
    }
}
