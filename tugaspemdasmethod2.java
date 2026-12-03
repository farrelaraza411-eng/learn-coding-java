package java1;

public class tugaspemdasmethod2 {

    // Melempar dua dadu, mengembalikan jumlahnya
    public static int rolldadu() {
        int dadu1 = (int) (Math.random() * 6) + 1;
        int dadu2 = (int) (Math.random() * 6) + 1;
        return dadu1 + dadu2;
    }
   // Memainkan satu match, true jika menang
    public static boolean playGame() {
        int jumlah = rolldadu();

        if (jumlah == 7 || jumlah == 11) {
            return true;                      // natural: menang
        }
        if (jumlah == 2 || jumlah == 3 || jumlah == 12) {
            return false;                     // craps: kalah
        }

        int point = jumlah;                      // jumlah lain jadi point
        while (true) {
            jumlah = rolldadu();
            if (jumlah == point) return true;    // dapat point lagi: menang
            if (jumlah == 7) return false;       // dapat 7: kalah
        }
    }

    public static void main(String[] args) {
        int menang = 0;

        for (int i = 1; i <= 10000; i++) {
            if (playGame()) {
                menang++;
            }
        }

        System.out.println("Jumlah game yang menang: " + menang);
    }
}
