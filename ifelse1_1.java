package java1;
import java.util.Scanner;
public class ifelse1_1 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai");
        int nilai = input.nextInt();
        if (nilai>0) {
            System.out.print("nilai positif");
        } else {
            System.out.print("nilai negatif");
        }
    }
}
