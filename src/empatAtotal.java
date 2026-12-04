public class empatAtotal {
    static int hitungtotal(int[] data){
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total;
    }

    public static void main(String[] args) {
        int[]angka = {2, 4, 6, 9};
        System.out.println(hitungtotal(angka));
    }
}
