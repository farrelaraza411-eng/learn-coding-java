package java1;
import java.util.Scanner;
public class whilesyarat {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.print("Jumlah angka: ");
        int jumlah = in.nextInt();
        int genap = 0;
        int ganjil = 0;
        for(int i = 1; i <= jumlah; i++) {
            System.out.println("angka ke- " + i + " : ");
            int angka = in.nextInt();
            if(angka % 2 ==0) {
                genap++;
            }else {
                ganjil++;
            }
        }
        System.out.println("genap: " + genap);
        System.out.println("ganjil: " + ganjil);
    }
}
