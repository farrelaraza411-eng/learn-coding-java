package java1;

public class carimax {
    //Buat method cariMax(int[] data) tanpa library.
    static int cariMax(int[] data) {
        int max = data[0];
        for(int i = 1; i < data.length; i++) {
            if(data[i] > max) {
                max = data[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] angka = {5, 10, 29, 12, 100};
        System.out.println(cariMax(angka));
    }

}
