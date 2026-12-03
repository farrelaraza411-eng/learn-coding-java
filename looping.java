package java1;
import java.util.Scanner;
public class looping {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("masukkan jumlah siswa: ");
        int n = in.nextInt();
        int total = 0;
        for(int i = 1; i <= n; i++) {
            System.out.println("nilai siswa: " + i);
            int nilai = in.nextInt();
            total += nilai;
        }
        double rata = (double) total/n;
        System.out.println("rerata siswa ngontol ini sebanyak: " + rata);
    }
}
