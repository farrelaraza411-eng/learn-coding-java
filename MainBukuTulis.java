package java1;

public class MainBukuTulis {
    public static  void main(String[] args) {
        BukuTulis buku = new BukuTulis(50, 200);
        Mahasiswa a = new Mahasiswa("A", 100, buku);
        a.tampil();
    }
}
