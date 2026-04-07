package P7.Pratikum1;
import java.util.Scanner;

public class MahasiswaDemo16 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumMhs = 5;
        sc.nextLine();

        MahasiswaBerprestasi16 list = new MahasiswaBerprestasi16();
        for (int i = 0; i < jumMhs; i++) {
            System.out.println("Data mahasiswa ke-" + (i + 1));

            System.out.print("NIM: ");
            String nim = sc.nextLine();

            System.out.print("Nama: ");
            String nama = sc.nextLine();

            System.out.print("Kelas: ");
            String kelas = sc.nextLine();

            System.out.print("IPK: ");
            String ip = sc.nextLine();
            Double ipk = Double.parseDouble(ip);

            Mahasiswa16 m = new Mahasiswa16(nim, nama, kelas, ipk);
            list.tambah(new Mahasiswa16(nim, nama, kelas, ipk));
            System.out.println("--------------------------");
        }
        System.out.println();
        list.tampil();
        System.out.println("--------------------------------------------");
        System.out.println("Pencarian Data");
        System.out.println("--------------------------------------------");
        System.out.println("Masukkan IPK mahasiswa yang dicari: ");
        System.out.print("IPK: ");
        double cari = sc.nextDouble();

        System.out.println("Menggunakan Sequential Searching");
        double posisi = list.sequentialSearching(cari);
        int pss = (int)posisi;
        list.tampilPosisi(cari, pss);
        list.tampilDataSearch(cari, pss);

        System.out.println("Menggunakan Binary Searching");
        double posisi2 = list.findBinarySearch(cari, 0, jumMhs-1);
        int pss2 = (int)posisi2;
        list.tampilPosisi(cari, pss2);
        list.tampilDataSearch(cari, pss2);

    }
}

