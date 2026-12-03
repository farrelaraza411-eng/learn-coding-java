package KelasTerbuka;

public class TestTriangle2D {
    public static void main(String[] args) {
        // 1. Segitiga default: (0,0), (1,1), (2,5)
        Triangle2D t0 = new Triangle2D();
        System.out.println("Segitiga default");
        System.out.println("  Luas    : " + t0.getArea());
        System.out.println("  Keliling: " + t0.getPerimeter());

        // 2. Segitiga besar: (0,0), (10,0), (0,10)
        Triangle2D besar = new Triangle2D(
            new MyPoint(0, 0), new MyPoint(10, 0), new MyPoint(0, 10));
        System.out.println("\nSegitiga besar");
        System.out.println("  Luas    : " + besar.getArea());
        System.out.println("  Keliling: " + besar.getPerimeter());

        // 3. Uji contains(MyPoint)
        System.out.println("\nUji titik");
        System.out.println("  (2, 2) di dalam segitiga besar? " + besar.contains(new MyPoint(2, 2)));
        System.out.println("  (8, 8) di dalam segitiga besar? " + besar.contains(new MyPoint(8, 8)));

        // 4. Uji contains(Triangle2D)
        Triangle2D kecil = new Triangle2D(
            new MyPoint(1, 1), new MyPoint(3, 1), new MyPoint(1, 3));
        System.out.println("\nUji segitiga di dalam segitiga");
        System.out.println("  segitiga besar memuat segitiga kecil? " + besar.contains(kecil));
        System.out.println("  segitiga kecil memuat segitiga besar? " + kecil.contains(besar));

        // 5. Uji overlaps
        Triangle2D sebagian = new Triangle2D(
            new MyPoint(4, 4), new MyPoint(12, 4), new MyPoint(4, 12));
        Triangle2D terpisah = new Triangle2D(
            new MyPoint(20, 20), new MyPoint(25, 20), new MyPoint(20, 25));
        // dua segitiga bersilangan (tidak ada sudut yang di dalam yang lain)
        Triangle2D bintangA = new Triangle2D(
            new MyPoint(0, 0), new MyPoint(10, 0), new MyPoint(5, 8));
        Triangle2D bintangB = new Triangle2D(
            new MyPoint(0, 6), new MyPoint(10, 6), new MyPoint(5, -2));

        System.out.println("\nUji tumpang tindih");
        System.out.println("  besar & sebagian : " + besar.overlaps(sebagian));
        System.out.println("  besar & terpisah : " + besar.overlaps(terpisah));
        System.out.println("  bintangA & bintangB: " + bintangA.overlaps(bintangB));
    }

}
