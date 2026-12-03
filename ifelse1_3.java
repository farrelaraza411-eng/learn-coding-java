package java1;
import java.util.Scanner;
public class ifelse1_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan nilai ujian: ");
        int nilai = input.nextInt();
        if (nilai >= 60){
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }
    }
}
