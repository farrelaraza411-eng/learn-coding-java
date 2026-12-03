package KelasTerbuka;

public class testBMI {
    public static void main(String[] args) {
        BMI bmi1 = new BMI("Kim Yang", 18, 145, 70);
        System.out.println("BMI untuk " + bmi1.ambilNama() + " adalah "
            + bmi1.hitungBMI() + " (" + bmi1.ambilStatus() + ")");

        BMI bmi2 = new BMI("Kim Yang", 18, 145, 5, 10);
        System.out.println("BMI untuk " + bmi2.ambilNama() + " adalah "
            + bmi2.hitungBMI() + " (" + bmi2.ambilStatus() + ")");

        BMI bmi3 = new BMI("Susan King", 25, 215, 5, 9);
        System.out.println("BMI untuk " + bmi3.ambilNama() + " adalah "
            + bmi3.hitungBMI() + " (" + bmi3.ambilStatus() + ")");
    }
}