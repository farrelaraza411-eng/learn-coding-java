package java1;
import java.util.Scanner;
public class empatcratarata {
    static double ratarata(int[] data) {
        int total = 0;
        for(int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return (double) total / data.length;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int banyakdata = in.nextInt();

        int[] angka = new int[banyakdata];

        for(int i = 0; i < angka.length; i++) {
            angka[i] = in.nextInt();
        }
        System.out.println(ratarata(angka));
    }
}
