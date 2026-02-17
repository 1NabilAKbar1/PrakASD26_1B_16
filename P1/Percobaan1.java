package P1;
import java.util.Scanner;
public class Percobaan1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai tugas: ");
        double tugas = sc.nextDouble();

        System.out.print("Masukkan nilai kuis: ");
        double kuis = sc.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = sc.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = sc.nextDouble();
        System.out.println("==========================");

        if (tugas > 100 || kuis > 100 || uts > 100 || uas > 100) {
            System.out.println("Nilai tidak valid");
            return;
        }

        double nilaiAngka = (tugas * 0.2) + (kuis * 0.2) + (uts * 0.3) + (uas * 0.3);

        String nilaiHuruf;
        if (nilaiAngka > 80) {
            nilaiHuruf = "A";
        } else if (nilaiAngka > 73) {
            nilaiHuruf = "B+";
        } else if (nilaiAngka > 65) {
            nilaiHuruf = "B";
        } else if (nilaiAngka > 60) {
            nilaiHuruf = "C+";
        } else if (nilaiAngka > 50) {
            nilaiHuruf = "C";
        } else if (nilaiAngka > 39) {
            nilaiHuruf = "D";
        } else {
            nilaiHuruf = "E";
        }

        System.out.printf(" Nilai Akhir: %.2f%n ", nilaiAngka);
        System.out.println("Nilai Huruf: " + nilaiHuruf);
        System.out.println("==========================");

        if (nilaiHuruf.equals("D") || nilaiHuruf.equals("E")) {
            System.out.println("ANDA TIDAK LULUS");
        } else {
            System.out.println("SELAMAT ANDA LULUS");
        }

    }
}