package java1;
import java.util.Scanner;
public class ifelse1_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("masukkan umur: ");
        int umur = input.nextInt();
        if (umur >= 17) {
            System.out.print("Boleh punya KTP");
        } else {
            System.out.print("Belum boleh punya ktp");
        }
    }
}
