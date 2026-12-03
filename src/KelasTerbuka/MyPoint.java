package KelasTerbuka;

public class MyPoint {
      private double x;
    private double y;

    /** Konstruktor tanpa argumen: titik (0, 0) */
    public MyPoint() {
        this(0, 0);
    }

    /** Konstruktor dengan koordinat x dan y */
    public MyPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    /** Jarak titik ini ke koordinat (x2, y2) */
    public double jarak(double x2, double y2) {
        return Math.sqrt((x2 - x) * (x2 - x) + (y2 - y) * (y2 - y));
    }

    /** Jarak titik ini ke titik lain */
    public double jarak(MyPoint titik) {
        return jarak(titik.x, titik.y);
    }

}
