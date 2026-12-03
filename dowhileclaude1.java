package java1;
import java.util.Scanner;
public class dowhileclaude1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukkan angka");
        int i = input.nextInt();
        while (i >= 1) {
            System.out.println(i);
            i--;
        }

    }
}
