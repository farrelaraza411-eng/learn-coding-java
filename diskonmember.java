package java1;
import javax.print.DocFlavor;
import java.util.Scanner;
public class diskonmember {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double diskon = 0.1;
        System.out.println("member bos?(ya/tidak) = ");
        String member = input.next();
        int totalBelanja = input.nextInt();
        int total;

        if (totalBelanja < 0) {
            System.out.println("tidak valid");
    } else if ( member == "ya" && totalBelanja >= 500000);
        {
            double potongan = diskon * totalBelanja;

            System.out.println("Total: " + totalBelanja);
        }

    }
}
