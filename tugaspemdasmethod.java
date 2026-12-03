package java1;

public class tugaspemdasmethod {
    public static double sqrt(long n) {
        double awal = 1;
        double akhir = (awal + n / awal) / 2;

        while (Math.abs(akhir - awal) >= 0.0001) {
            akhir = awal;
            awal = (akhir + n / akhir ) / 2;
        }
        return awal;
    }
    public static void main(String[] args) {
        System.out.println(sqrt(16));
        System.out.println(sqrt(2));
        System.out.println(sqrt(100));
    }
}
