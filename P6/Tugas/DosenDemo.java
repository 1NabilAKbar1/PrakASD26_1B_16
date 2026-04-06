package P6.Tugas;
import java.util.Scanner;
public class DosenDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataDosen list = new DataDosen();
        int pilih;

        do {
            System.out.println("\n=== MENU DATA DOSEN ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Sorting ASC (Bubble Sort)");
            System.out.println("4. Sorting DSC (Insertion Sort)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (pilih) {
                case 1:
                    System.out.print("Kode: ");
                    String kd = sc.nextLine();

                    System.out.print("Nama: ");
                    String name = sc.nextLine();

                    System.out.print("Jenis Kelamin (True = Laki-Laki, False = Perempuan): ");
                    boolean jk = sc.nextBoolean();

                    System.out.print("Usia: ");
                    int age = sc.nextInt();

                    Dosen d = new Dosen(kd, name, jk, age);
                    list.tambahData(d);
                    break;
                case 2:
                    list.tampil();
                    break;
                case 3:
                    list.SortingASC();
                    list.tampil();
                    break;
                case 4:
                    list.SortingDESC();
                    list.tampil();
                    break;
            }
        } while (pilih != 0);
    }
}
