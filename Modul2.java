package java1;
import java.util.Scanner;
public class Modul2 {
    public static void main(String[] args) {
        int jamKerja, upah, lembur, denda, total;
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jam kerja: ");
        jamKerja = input.nextInt();
        upah = jamKerja * 5000;
        denda = 0;
        lembur = 0;
        if (jamKerja > 60) {
            lembur =  (jamKerja - 60) * 6000;
            upah = 60 * 5000;

        } else if (jamKerja < 50){
            denda = 1000;

        } else {

        }
        total = upah + lembur - denda;
        System.out.println("Jam Kerja: ");
        System.out.println("Upah      =Rp " + upah);
        System.out.println("Lembur    =Rp " + lembur);
        System.out.println("Denda     =Rp " + denda);
        System.out.println("--------------------" );
        System.out.println("Total     =Rp " + total);
    }
}
