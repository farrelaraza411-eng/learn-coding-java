package java1;

public class empatBgenap {
    static int cariGenap(int[] data) {
        int genap = 0;
        for(int i = 0; i < data.length; i++) {
            if (data[i] % 2 == 0) {
                genap++;
            }
        }
        return genap;
    }
    public static void main(String[] args) {
        int angka[] = {4, 5, 9, 10, 8};
        System.out.println(cariGenap(angka));
    }

}
