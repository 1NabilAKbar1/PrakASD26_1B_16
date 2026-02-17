package P1;
import java.util.Scanner;
public class Tugas2 {
    static Scanner sc = new Scanner(System.in);

    static void inputJadwal(String[][] jadwal, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("Data ke-" + (i + 1));
            System.out.print("Nama Mata Kuliah: ");
            jadwal[i][0] = sc.nextLine();
            System.out.print("Ruang: ");
            jadwal[i][1] = sc.nextLine();
            System.out.print("Hari: ");
            jadwal[i][2] = sc.nextLine();
            System.out.print("Jam: ");
            jadwal[i][3] = sc.nextLine();
            System.out.println();
        }
    }

    static void tampilSemua(String[][] jadwal, int n) {
        System.out.println("==============================================================");
        System.out.printf("%-25s %-15s %-10s %-12s\n",
                "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("==============================================================");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-25s %-15s %-10s %-12s\n",
                    jadwal[i][0],
                    jadwal[i][1],
                    jadwal[i][2],
                    jadwal[i][3]);
        }
        System.out.println("==============================================================");
    }

    static void cariHari(String[][] jadwal, int n) {
        System.out.print("Masukkan hari yang dicari: ");
        String hari = sc.nextLine();

        System.out.println("==============================================================");
        System.out.printf("%-25s %-15s %-10s %-12s\n",
                "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("==============================================================");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.printf("%-25s %-15s %-10s %-12s\n",
                        jadwal[i][0],
                        jadwal[i][1],
                        jadwal[i][2],
                        jadwal[i][3]);
            }
        }
        System.out.println("==============================================================");
    }

    static void cariMatkul(String[][] jadwal, int n) {
        System.out.print("Masukkan nama mata kuliah: ");
        String matkul = sc.nextLine();

        System.out.println("==============================================================");
        System.out.printf("%-25s %-15s %-10s %-12s\n",
                "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("==============================================================");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(matkul)) {
                System.out.printf("%-25s %-15s %-10s %-12s\n",
                        jadwal[i][0],
                        jadwal[i][1],
                        jadwal[i][2],
                        jadwal[i][3]);
            }
        }
        System.out.println("==============================================================");
    }

    public static void main(String[] args) {

        System.out.print("Jumlah jadwal: ");
        int n = Integer.parseInt(sc.nextLine());

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal, n);

        System.out.println();
        tampilSemua(jadwal, n);

        System.out.println();
        cariHari(jadwal, n);

        System.out.println();
        cariMatkul(jadwal, n);
    }
}
