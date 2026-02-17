package P1;
import java.util.Scanner;
public class Percobaan3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("======================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("======================");

        String matkul[] = {
                "Pancasila",
                "Konsep Teknologi Informasi",
                "Critical Thinking dan Problem Solving",
                "Matematika Dasar",
                "Bahasa Inggris",
                "Dasar Pemrograman",
                "Praktikum Dasar Pemrograman",
                "Keselamatan dan Kesehatan Kerja"
        };
        int sks[] = { 2, 2, 2, 3, 2, 2, 3, 2 };
        double[] nilaiAngka = new double[matkul.length];
        double[] nilaiSetara = new double[matkul.length];
        String[] nilaiHuruf = new String[matkul.length];


        double IP = 0.0;
        for (int i = 0; i < matkul.length; i++) {
            System.out.print("Masukkan nilai angka untuk MK " + matkul[i] + " : ");
            nilaiAngka[i] = sc.nextDouble();

            if (nilaiAngka[i] > 80 && nilaiAngka[i] <= 100) {
                nilaiHuruf[i] = "A";
                nilaiSetara[i] = 4;
            } else if (nilaiAngka[i] > 73) {
                nilaiHuruf[i] = "B+";
                nilaiSetara[i] = 3.5;
            } else if (nilaiAngka[i] > 65) {
                nilaiHuruf[i] = "B";
                nilaiSetara[i] = 3;
            } else if (nilaiAngka[i] > 60) {
                nilaiHuruf[i] = "C+";
                nilaiSetara[i] = 2.5;
            } else if (nilaiAngka[i] > 50) {
                nilaiHuruf[i] = "C";
                nilaiSetara[i] = 2;
            } else if (nilaiAngka[i] > 39) {
                nilaiHuruf[i] = "D";
                nilaiSetara[i] = 1;
            } else {
                nilaiHuruf[i] = "E";
                nilaiSetara[i] = 0;
            }
        }
        System.out.println("\nHasil Konversi Nilai");
        System.out.println("MK | Nilai Angka | Nilai Huruf | Bobot");

        for (int i = 0; i < matkul.length; i++) {
            IP += nilaiSetara[i] * sks[i];
        }
        IP = IP / 18.0;
        for (int i = 0; i < matkul.length; i++) {
            System.out.println(
                    matkul[i] + " | " +
                            nilaiAngka[i] + " | " +
                            nilaiHuruf[i] + " | " +
                            nilaiSetara[i]);
        }

        System.out.printf("IP Semester Anda adalah: %.2f%n", IP);
    }
}
