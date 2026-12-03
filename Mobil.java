package java1;

public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private double waktu;
    private double kecepatan;
    private double jarak;

    public void setNoPlat(String s) {
        noPlat = s;
    }

    public void setWarna(String s) {
        warna = s;
    }

    public void setManufaktur(String s) {
        manufaktur = s;
    }

    public void setKecepatan(int i) {
        kecepatan = i;
    }

    public void setWaktu(double w) {
        waktu = w;
    }

    public double ubahSekon(double jam) {
        return jam * 3600;
    }

    private double ubahKecepatan(double kmh) {
        return kmh * 1000 / 3600;
    }

    public double hitungJarak() {
        jarak = kecepatan * waktu;
        return jarak;
    }

    public void displayMessage() {
        System.out.println("Mobil Anda adalah bermerek " + manufaktur);

        System.out.println("mempunyai nomor plat " + noPlat);
        System.out.println("serta memiliki warna " + warna);
        System.out.println("dan mampu menempuh kecepatan " + kecepatan);
        System.out.println("selama " + waktu + " detik");
        System.out.printf("dengan jarak tempuh %.2f km%n", hitungJarak() / 1000);
    }
}
