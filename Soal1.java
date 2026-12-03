package java1;
import java.util.Scanner;
public class Soal1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int operator1, operator2, hasilpenjumlahan, hasilpengurangan, hasilperkalian, hasilpembagian;
        System.out.print("masukkan operator 1: ");
        operator1 = input.nextInt();
        System.out.print("masukkan operator 2: ");
        operator2 = input.nextInt();
        hasilpenjumlahan = operator1 + operator2;
        hasilpengurangan = operator1 - operator2;
        hasilperkalian = operator1 * operator2;
        System.out.println("maka hasil penjumlahan: " + hasilpenjumlahan);
        System.out.println("maka hasil pengurangan: " + hasilpengurangan);
        System.out.println("maka hasil perkalian: " + hasilperkalian);
        System.out.println("maka hasil pembagian: " + (double) operator1/operator2);
    }
}
