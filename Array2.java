package java1;
import java.util.Scanner;

public class Array2 {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        String nama[] = new String[10];
        int[][] coba = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 11, 12}};
        double[][] bank = new double[2][3];
        double nilaiRata2 = 0;
        double nilaiMax, nilaiMin;
        int i, j;
        System.out.println(" i    j  coba[i][j]");
        for (i = 0; i < 4; i++) {
            for (j = 0; j < 3; j++) {
                System.out.printf("%2d %2d %3d\n", i, j, coba[i][j]);
                nilaiRata2 += coba[i][j];
            }
        }
        for (i = 0; i <= 1; i++) {
            for (j = 0; j < 3; j++) {
                bank[i][j] = i * 0.5 + j * 0.25;
            }
        }
        for (i = 0; i <= 1; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print(bank[i][j] + " ");
            }
        }
        nilaiRata2 = nilaiRata2 / 12;
        nilaiMax = bank[0][0];
        nilaiMin = bank[0][0];
        for (i = 0; i <= 1; i++) {
            for (j = 0; j < 3; j++) {
                if (bank[i][j] > nilaiMax) {
                    nilaiMax = bank[i][j];
                }
                if (bank[i][j] < nilaiMin) {
                    nilaiMin = bank[i][j];
                }
            }
        }
        System.out.println();
        System.out.println("Nilai rata-rata coba: " + nilaiRata2);
        System.out.println("Nilai maksimum bank: " + nilaiMax);
        System.out.println("Nilai minimum bank: " + nilaiMin);
    }
}





