package P3.Mahasiswa;

import P2.Percobaan1.mahasiswa17;
import java.util.Scanner;
public class MahasiswaDemo17 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String dummy;
        Mahasiswa17[] arrayOfMahasiswa17 = new Mahasiswa17[3];
        for (int i = 0; i < 3; i++) {
            arrayOfMahasiswa17[i] = new Mahasiswa17();
            System.out.println("Masukkan data mahasiswa ke-" +(i+1));
            System.out.print("NIM      :");
            arrayOfMahasiswa17[i].nim = sc.nextLine();
            System.out.print("Nama     :");
            arrayOfMahasiswa17[i].nama = sc.nextLine();
            System.out.print("Kelas    :");
            arrayOfMahasiswa17[i].kelas = sc.nextLine();
            System.out.print("IPK      :");
            dummy = sc.nextLine();
            arrayOfMahasiswa17[i].ipk = Float.parseFloat(dummy);
            System.out.println("--------------------------------------");
        }
        
        for (int i = 0; i < 3; i++) {
            System.out.println("NIM     :" +arrayOfMahasiswa17[i].nim);
            System.out.println("Nama    :" +arrayOfMahasiswa17[i].nama);
            System.out.println("Kelas   :" +arrayOfMahasiswa17[i].kelas);
            System.out.println("IPK     :" +arrayOfMahasiswa17[i].ipk);
            System.out.println("--------------------------------------");

        }
    }
}
