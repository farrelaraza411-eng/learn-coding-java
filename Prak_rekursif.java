package java1;
import java.util.Scanner;
public class Prak_rekursif {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan bilangan : ");
        int bilangan = in.nextInt();

        if (bilangan < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif");
        } else {
            int hasil = faktorial(bilangan);
            System.out.println("Nilai dari " + bilangan + "! adalah " + hasil);
        }
    }
    private static int faktorial(int bil){
            if(bil<=1) {
                return 1;
            }
            else
                return (bil * faktorial(bil-1));
        }
}
