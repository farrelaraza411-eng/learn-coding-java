package KelasTerbuka;

public class bmimesin {
    private String nama;
    private int umur;
    private double berat;   // dalam pound
    private double tinggi;  // dalam inci

    public static final double KILOGRAM_PER_POUND = 0.45359237;
    public static final double METER_PER_INCI = 0.0254;

    /** Konstruktor utama: nama, umur, berat, dan tinggi (dalam inci) */
    public bmimesin(String nama, int umur, double berat, double tinggi) {
        this.nama = nama;
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    /** Konstruktor dengan nama, berat, dan tinggi (umur otomatis 20) */
    public bmimesin(String nama, double berat, double tinggi) {
        this(nama, 20, berat, tinggi);
    }

    /** Konstruktor baru (soal 10.2): nama, umur, berat,
     *  kaki (feet), dan inci (inches) */
    public bmimesin(String nama, int umur, double berat, double kaki, double inci) {
        // 1 kaki = 12 inci, lalu panggil konstruktor utama
        this(nama, umur, berat, kaki * 12 + inci);
    }

    /** Menghitung nilai BMI = berat (kg) / tinggi (meter) pangkat 2 */
    public double hitungBMI() {
        double beratKg = berat * KILOGRAM_PER_POUND;
        double tinggiMeter = tinggi * METER_PER_INCI;
        double bmi = beratKg / (tinggiMeter * tinggiMeter);
        return Math.round(bmi * 100) / 100.0; // dibulatkan 2 angka di belakang koma
    }

    /** Menentukan status berdasarkan nilai BMI */
    public String ambilStatus() {
        double bmi = hitungBMI();
        if (bmi < 18.5)
            return "Kurus";
        else if (bmi < 25)
            return "Normal";
        else if (bmi < 30)
            return "Kelebihan berat badan";
        else
            return "Obesitas";
    }

    public String ambilNama() {
        return nama;
    }

    public int ambilUmur() {
        return umur;
    }

    public double ambilBerat() {
        return berat;
    }

    public double ambilTinggi() {
        return tinggi;
    }
    
}
