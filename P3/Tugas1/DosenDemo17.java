package P3.Tugas1;

import java.util.Scanner;

public class DosenDemo17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Jumlah Dosen: ");
        int jumlah = Integer.parseInt(sc.nextLine());
        Dosen17[] arraDosen17 = new Dosen17[jumlah];
        String kode, nama, jkInput;
        boolean jenisKelamin;
        int usia;

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan Data Dosen ke-" + (i + 1));
            System.out.print("Kode          : ");
            kode = sc.nextLine();
            System.out.print("Nama          : ");
            nama = sc.nextLine();
            System.out.print("Jenis Kelamin : ");
            jkInput = sc.nextLine();
            System.out.print("Usia          : ");
            usia = Integer.parseInt(sc.nextLine());
            System.out.println("--------------------------------------");

            jenisKelamin = jkInput.equalsIgnoreCase("Pria");

            arraDosen17[i] = new Dosen17(kode, nama, jenisKelamin, usia);

        }
        int i = 1;
        System.out.println("\nMENAMPILKAN DATA DOSEN:");
            for (Dosen17 d : arraDosen17) {
            System.out.println("Data Dosen ke-" + i);
            System.out.println("Kode          : " + d.kode);
            System.out.println("Nama          : " + d.nama);
            System.out.println("Jenis Kelamin : " + (d.jenisKelamin ? "Pria" : "Wanita"));
            System.out.println("Usia          : " + d.usia);
            System.out.println("--------------------------------");
            i++;
            }

        DataDosen17 dataDosen = new DataDosen17();
        dataDosen.dataSemuaDosen(arraDosen17);
        dataDosen.jumlahDosenPerJenisKelamin(arraDosen17);
        dataDosen.rerataUsiaDosenPerJenisKelamin(arraDosen17);
        dataDosen.infoDosenPalingTua(arraDosen17);
        dataDosen.infoDosenPalingMuda(arraDosen17);
    }
}
