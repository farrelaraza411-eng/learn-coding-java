package java1;
import java.util.Scanner;

public class mainhackerrank {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String nama = in.nextLine();
        int tingkat = in.nextInt();
        if(tingkat < 1 || tingkat > 3) {
            System.out.println("Pilihan tidak valid!");
            return;
        }
        Pendaki p = new Pendaki(nama, tingkat);
        Perlengkapan energy = new Perlengkapan("Energy Pack", "energy");
        Perlengkapan treasure = new Perlengkapan("Treasure Map", "treasure");
        Perlengkapan supply = new Perlengkapan("Supply Pack", "supply");
        for(int i = 1; i <= 12; i++) {
            p.berjalan();

            if(p.getstamina() <= 0) {
                break;
            }

            if(i % 3 == 0) {
                p.hadapicuaca();
            }
            if(i % 4 == 0) {
                p.kumpulkanlogistik();
            }
            if(i == 5 && p.getstamina() > 0) {
                energy.gunakan(p);
            }
            if(i == 8 && p.getstamina() > 0) {
                treasure.gunakan(p);
            }
            if(i == 11 && p.getstamina() > 0) {
                supply.gunakan(p);
            }
        }
        p.tampil();
    }
}
    class Pendaki {
        private String nama;
        private int stamina;
        private int tingkat;
        private int score;
        private int langkah;
        private int logistik;
        
        Pendaki(String nama, int tingkat) {
            this.nama = nama;
            this.tingkat = tingkat;
            this.stamina = 100;
            this.score = 0;
            this.langkah = 0;
            this.logistik = 0;
        }
        void hadapicuaca() {
            int batas = 0;
            switch(tingkat){
                case 1:
                    batas = 20;
                    break;
                case 2:
                    batas = 30;
                    break;
                case 3:
                    batas = 40;
                    break;
            }
            if(stamina >= batas) {
                score += 15;
            } else {
                stamina -= 10;
            }
        }
        void setStamina(int stamina) {
            this.stamina = stamina;
        }
        int getScore() {
            return score;
        }
        void setScore(int score) {
            this.score = score;
        }
        int getLogistik() {
            return logistik;
        }
        void setLogistik(int logistik) {
            this.logistik = logistik;
        }
        void kumpulkanlogistik() {
            logistik += 5;
            score += 10;
        }
        void berjalan() {
            switch(tingkat) {
                case 1:
                    stamina -= 5;
                    break;
                case 2:
                    stamina -= 8;
                    break;
                case 3:
                    stamina -= 12;
                    break;
            }
            score += 5;
            langkah++;
        }
        int getstamina() {
            return stamina;
        }
        void tampil(){
            String level = "";
            switch(tingkat) {
                case 1:
                    level = "Easy";
                    break;
                case 2:
                    level = "Medium";
                    break;
                case 3:
                    level = "Hard";
                    break;
            }
            String status;
            if(stamina <= 0) {
                status = "GAME OVER";
            } else {
                status = "FINISH";
            }
            System.out.println("Nama       : " + nama);
            System.out.println("Kesulitan  : " + level);            
            System.out.println("Langkah    : " + langkah); 
            System.out.println("Stamina    : " + stamina);           
            System.out.println("Score      : " + score);           
            System.out.println("Logistik   : " + logistik);           
            System.out.println("Status     : " + status);           
        }

 }

 class Perlengkapan { 
    private String namaPerlengkapan;
    private String jenisEfek;

    Perlengkapan(String namaPerlengkapan, String jenisEfek) {
        this.namaPerlengkapan = namaPerlengkapan;
        this.jenisEfek = jenisEfek;
    }

    void gunakan(Pendaki pendaki) {
        switch (jenisEfek) {
            case "energy":
                pendaki.setStamina(pendaki.getstamina() + 25);
                if(pendaki.getstamina() > 100) {
                    pendaki.setStamina(100);
                }
                break;
            case "treasure":
                pendaki.setScore(pendaki.getScore() + 30);
                break;
            case "supply":
                pendaki.setLogistik(pendaki.getLogistik() + 10);
                break;
        }
    }

 }