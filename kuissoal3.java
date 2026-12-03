package java1;
import java.util.Scanner;
public class kuissoal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukkan air di dandang (ml): ");
        int air = input.nextInt();
        int menit = 0;
        while (air > 500) {
            air -=200;
            menit -=15;
            System.out.println("Menit ke- " + menit + " Sisa air " + air + "ml");
        }
        System.out.println("air mencapai batas bawah");
    }
}
