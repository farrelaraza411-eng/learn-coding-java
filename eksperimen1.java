package java1;
import java.util.Scanner;
public class eksperimen1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nilai1, nilai2, hasil;
        System.out.println("masukkan nilai 1: ");
        nilai1 = input.nextInt();
        System.out.println("masukkan nilai 2: ");
        nilai2 = input.nextInt();
        hasil = nilai1 % nilai2;
        System.out.println("maka hasilnya: " + hasil);
    }
}
