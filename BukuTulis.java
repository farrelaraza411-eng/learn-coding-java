package java1;

public class BukuTulis {
    private int jumlahLembar;
    private int halamanPerLembar;
    private int kataPerHalaman;

    public BukuTulis(int jumlahLembar, int kataPerHalaman) {
        this.jumlahLembar = jumlahLembar;
        this.kataPerHalaman = kataPerHalaman;
    }

    public int getTotalHalaman() {
        return jumlahLembar * halamanPerLembar;
    }

    public int getKataPerHalaman() {
        return kataPerHalaman;
    }

}
