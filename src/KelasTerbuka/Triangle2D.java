package KelasTerbuka;

public class Triangle2D {
    private MyPoint p1;
    private MyPoint p2;
    private MyPoint p3;

    /** Konstruktor tanpa argumen: segitiga default dengan titik
     *  (0, 0), (1, 1), dan (2, 5) */
    public Triangle2D() {
        this(new MyPoint(0, 0), new MyPoint(1, 1), new MyPoint(2, 5));
    }

    /** Konstruktor segitiga dengan tiga titik yang ditentukan */
    public Triangle2D(MyPoint p1, MyPoint p2, MyPoint p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    

    // ===== Getter dan setter =====

    public MyPoint getP1() {
        return p1;
    }

    public MyPoint getP2() {
        return p2;
    }

    public MyPoint getP3() {
        return p3;
    }

    public void setP1(MyPoint p1) {
        this.p1 = p1;
    }

    public void setP2(MyPoint p2) {
        this.p2 = p2;
    }

    public void setP3(MyPoint p3) {
        this.p3 = p3;
    }

    // ===== Luas dan keliling =====

    /** Mengembalikan luas segitiga (rumus luas dari koordinat titik sudut) */
    public double getArea() {
        double hasil = p1.getX() * (p2.getY() - p3.getY())
                     + p2.getX() * (p3.getY() - p1.getY())
                     + p3.getX() * (p1.getY() - p2.getY());
        return Math.abs(hasil) / 2;
    }

    /** Mengembalikan keliling segitiga */
    public double getPerimeter() {
        return p1.jarak(p2) + p2.jarak(p3) + p3.jarak(p1);
    }

    // ===== Contains dan overlaps =====

    /** Mengembalikan true jika titik p berada di dalam segitiga ini
     *  (titik yang tepat di tepi dianggap di dalam) */
    public boolean contains(MyPoint p) {
        double d1 = arah(p1, p2, p);
        double d2 = arah(p2, p3, p);
        double d3 = arah(p3, p1, p);

        boolean adaNegatif = d1 < 0 || d2 < 0 || d3 < 0;
        boolean adaPositif = d1 > 0 || d2 > 0 || d3 > 0;

        // di dalam jika titik berada di sisi yang sama untuk ketiga sisi
        return !(adaNegatif && adaPositif);
    }

    /** Mengembalikan true jika segitiga t berada sepenuhnya di dalam segitiga ini */
    public boolean contains(Triangle2D t) {
        return contains(t.p1) && contains(t.p2) && contains(t.p3);
    }

    /** Mengembalikan true jika segitiga t saling tumpang tindih dengan segitiga ini */
    public boolean overlaps(Triangle2D t) {
        // 1. Ada sudut segitiga t di dalam segitiga ini
        if (contains(t.p1) || contains(t.p2) || contains(t.p3))
            return true;

        // 2. Ada sudut segitiga ini di dalam segitiga t
        if (t.contains(p1) || t.contains(p2) || t.contains(p3))
            return true;

        // 3. Ada sisi yang saling berpotongan
        MyPoint[] titikA = {p1, p2, p3};
        MyPoint[] titikB = {t.p1, t.p2, t.p3};
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (sisiBerpotongan(titikA[i], titikA[(i + 1) % 3],
                                    titikB[j], titikB[(j + 1) % 3]))
                    return true;
            }
        }
        return false;
    }

    // ===== Metode bantu =====

    /** Menentukan titik c berada di sisi mana dari garis a -> b.
     *  Positif = sebelah kiri, negatif = sebelah kanan, 0 = tepat di garis */
    private static double arah(MyPoint a, MyPoint b, MyPoint c) {
        return (b.getX() - a.getX()) * (c.getY() - a.getY())
             - (b.getY() - a.getY()) * (c.getX() - a.getX());
    }

    /** Mengecek apakah titik c (yang sudah segaris dengan a-b)
     *  berada di antara titik a dan b */
    private static boolean diAntara(MyPoint a, MyPoint b, MyPoint c) {
        return c.getX() >= Math.min(a.getX(), b.getX())
            && c.getX() <= Math.max(a.getX(), b.getX())
            && c.getY() >= Math.min(a.getY(), b.getY())
            && c.getY() <= Math.max(a.getY(), b.getY());
    }

    /** Mengecek apakah ruas garis a-b berpotongan dengan ruas garis c-d */
    private static boolean sisiBerpotongan(MyPoint a, MyPoint b, MyPoint c, MyPoint d) {
        double d1 = arah(a, b, c);
        double d2 = arah(a, b, d);
        double d3 = arah(c, d, a);
        double d4 = arah(c, d, b);

        // c dan d berada di sisi berlawanan dari a-b, dan a dan b berlawanan dari c-d
        if (((d1 > 0 && d2 < 0) || (d1 < 0 && d2 > 0))
            && ((d3 > 0 && d4 < 0) || (d3 < 0 && d4 > 0)))
            return true;

        // kasus bersentuhan: salah satu titik tepat di garis lainnya
        if (d1 == 0 && diAntara(a, b, c)) return true;
        if (d2 == 0 && diAntara(a, b, d)) return true;
        if (d3 == 0 && diAntara(c, d, a)) return true;
        if (d4 == 0 && diAntara(c, d, b)) return true;

        return false;
    }

}
