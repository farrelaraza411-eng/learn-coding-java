package java1;
import java.util.Date;
public class TestDate {
    public static void main(String[] args) {

        long[] waktu = {
                10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L, 10000000000L, 1794284202489L
        };

        for (int i = 0; i < waktu.length; i++) {

            Date tanggal = new Date(waktu[i]);

            System.out.println(tanggal.toString());
        }
        long saatIni = System.currentTimeMillis();
        System.out.println(saatIni);
    }
}
