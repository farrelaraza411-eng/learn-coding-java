package java1;
import java.util.Scanner;
public class ifelseif2_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nilai = input.nextInt();
        if( nilai > 0){
            System.out.print("positif");
        } else if ( nilai < 0){
            System.out.print("negatif");
        } else {
            System.out.print("NOL");
        }
    }
}
