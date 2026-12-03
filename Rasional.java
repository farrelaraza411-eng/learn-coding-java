package java1;

public class Rasional {
    private int pembilang, penyebut;
    public Rasional() {
        pembilang = 0;
        penyebut = 0;
    }
    public Rasional(int pbl, int pyb) {
        pembilang = pbl;
        penyebut = pyb;
    }
    // mengecek suatu bilangan adalah rasional atau bukan
    public boolean isRasional() {
        return (penyebut != 0);
    }
    //menyederhakan bilangan rasional
    public void sederhana() {
        int temp, A, B;
        if(penyebut == 0) {
            return;
        }
        A = (pembilang < penyebut) ? penyebut : pembilang;
        B = (pembilang < penyebut) ? pembilang : penyebut;

        while ( B != 0) {
            temp = A % B;
            A = B;
            B = temp;
        }

        pembilang /= A;
        penyebut /= A;
    }
    public double Cast() {
        return (penyebut == 0.0) ? 0.0 : (double) pembilang / (double) penyebut;
    }
    //operator >
    public boolean moreThan(Rasional A) {
        return (pembilang * A.penyebut > penyebut * A.pembilang);
    }
    //operator Unary ---> A = -A

    public void negasi() {
        pembilang = -pembilang;
    }
    public void unaryPlus(Rasional A) {
        pembilang = pembilang * A.penyebut + penyebut * A.pembilang;
        penyebut *= A.penyebut;
    }
    public void unaryMinus(Rasional A) {
        pembilang = pembilang * A.penyebut - penyebut * A.pembilang;
        penyebut *= A.penyebut;
    }
    public void unarykali(Rasional A) {
        pembilang *= A.pembilang;
        penyebut *= A.penyebut;
    }
    public void unaryBagi(Rasional A) {
        pembilang *= A.penyebut;
        penyebut *= A.pembilang;
    }
    public void cetak() {
        System.out.println(pembilang + "/" + penyebut);
    }

}
