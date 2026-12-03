package java1;
import java.util.Scanner;
public class KonversiDetik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int detik = input.nextInt();
        int jam = detik /3600;
        int menit = (detik % 3600) / 60;
        int sisa = detik % 60;

        System.out.println(jam + "jam " + menit + "menit " + sisa + " detik");
    }
}
