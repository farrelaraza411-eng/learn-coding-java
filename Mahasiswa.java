package java1;

public class Mahasiswa {
    private String nama;
    private int kataPerHari;
    private BukuTulis buku;

    public Mahasiswa(String nama, int kataPerHari, BukuTulis buku) {
        this.nama = nama;
        this.kataPerHari = kataPerHari;
        this.buku = buku;
    }

    public double halamanPerHari() {
        return (double) kataPerHari / buku.getKataPerHalaman();
    }

    public double hitungLamaHabis() {
        return buku.getTotalHalaman() / halamanPerHari();
    }

    public void tampil() {
        System.out.println("Mahasiswa " + nama + " menulis " + kataPerHari + " kata per hari");
        System.out.println("Total halaman buku : " + buku.getTotalHalaman());
        System.out.println("Halaman terpakai per hari : " + halamanPerHari());
        System.out.println("Buku habis dalam " + hitungLamaHabis() + " hari");
    }
}
