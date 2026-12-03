package KelasTerbuka;

public class MainRumus {

    public static int LuasPersegiPanjang(int panjang, int lebar) {
        return panjang * lebar;
    }
    public static int KelilingPersegiPanjang(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }
    public static double KelilingLingkaran(double jari2) {
        return 2 * Math.PI * jari2;
    }
    public static double LuasLingkaran(double jari2) {
        return Math.PI * jari2 * jari2;
    }
}
