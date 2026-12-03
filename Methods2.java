package java1;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Methods2 {
    public static void main(String[] args) {
        long waktu = System.currentTimeMillis();
        Date tanggal = new Date(waktu);
        SimpleDateFormat format = new SimpleDateFormat("MMMM dd, yyyy HH:mm:ss");
        System.out.println("Current date and time is " + format.format(tanggal));
    }
}