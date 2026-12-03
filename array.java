package java1;
import java.util.Scanner;
public class array {
    static void main() {
        int nilai[] = new int[40];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i<nilai.length; i++) {
            System.out.print("mahasiswa ke: " + i + ":");
            nilai[i] = input.nextInt();
        }
    }
}
