package java1;

public class bukuclaude {
    public static void main(String[] args) {
        BukuLatihan B1 = new BukuLatihan("Sejarah", 200);
        B1.print();
        BukuLatihan B2 = new BukuLatihan("Matematika", 300);
        B2.print();
    }
}

class BukuLatihan{
    String judul;
    int halaman;

    BukuLatihan(String judul, int halaman) {
        this.judul = judul;
        this.halaman = halaman;
    }
    void print() {
        System.out.println(judul +  " sebanyak " + halaman + " halaman");
    }
}
