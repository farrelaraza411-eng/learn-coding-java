package java1;
import java.util.Scanner;
public class jam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nilai = input.nextInt();
        if(nilai >= 5 && nilai <= 10) {
            System.out.println("Pagi");
        } else if(nilai >=11 && nilai <= 14) {
            System.out.println("Siang");
        } else if(nilai >= 15 && nilai <= 18) {
            System.out.println("Sore");
        } else {
            System.out.println("malam");
        }
    }
}
