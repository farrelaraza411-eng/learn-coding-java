package java1;
import java.util.Scanner;

public class Methods1 {
    public static int count(String str, char a) {
        int jumlah = 0;
        
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah string: ");
        String str = input.nextLine();

        System.out.print("Masukkan karakter yang dicari: ");
        char a = input.nextLine().charAt(0);

        int hasil = count(str, a);
        System.out.println("Jumlah kemunculan karakter '" + a + "' dalam string adalah: " + hasil);

        input.close();
    }
}
