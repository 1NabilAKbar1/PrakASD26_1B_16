package P3.MataKuliah;
import java.util.Scanner;
public class MataKuliahDemo17 {
   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
   
    String kode, nama, dummy;
    int sks, jumlahJam;
    System.out.print("Masukkan jumlah MataKuliah: ");
    int jumlah = Integer.parseInt(sc.nextLine());
    
    MataKuliah17[] arrayOfMataKuliah17 = new MataKuliah17[jumlah];
   
     for (int i = 0; i < jumlah; i++) {
        System.out.println("Masukkan Data Matakuliah ke-" +((i+1)));
        System.out.print("Kode      :");
        kode = sc.nextLine();
        System.out.print("Nama      :");
        nama = sc.nextLine();
        System.out.print("SKS       :");
        dummy = sc.nextLine();
        sks = Integer.parseInt(dummy);
        System.out.print("Jumlah Jam:");
        dummy = sc.nextLine();
        jumlahJam = Integer.parseInt(dummy);
        System.out.println("--------------------------------------");       

        arrayOfMataKuliah17[i] = new MataKuliah17(kode, nama ,sks, jumlahJam);
    }

    for (int i = 0; i < jumlah; i++) {
        System.out.println("Data Matakuliah ke-" +(i+1));
        System.out.println("Kode        :"+arrayOfMataKuliah17[i].kode);
        System.out.println("Nama        :"+arrayOfMataKuliah17[i].nama);
        System.out.println("SKS         :"+arrayOfMataKuliah17[i].sks);
        System.out.println("Jumlah Jam  :"+arrayOfMataKuliah17[i].jumlahJam);
        System.out.println("--------------------------------------");       
    }
   } 
}
