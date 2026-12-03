package java1;
import java.util.Scanner;
public class dowhileclaude2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int i;
        int saldoawal = 500000;
        int total = 0;
        do{
            System.out.print("masukkan nilai: ");
            i = in.nextInt();
            total += i;
        } while ( i != 0);
            System.out.println("jumlah : " + total);

    }
}
