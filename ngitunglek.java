package java1;
import java.util.*;
import java.io.*;

public class ngitunglek {

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String nama = sc.nextLine();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int rata = (a+b+c)/3;
        char grade;

        if(rata >= 85) { grade = 'A'; }
        else if(rata >= 75) { grade = 'B'; }
        else if(rata >= 65) { grade = 'C'; }
        else if(rata >= 50) { grade = 'D'; }
        else { grade = 'E'; }

        System.out.println("Nama: " + nama);
        System.out.printf("Rata-rata: %d | Grade: %c", rata, grade);
    }
}
