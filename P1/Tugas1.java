package P1;
import java.util.Scanner;
public class Tugas1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] kode = { "A", "B", "D", "E", "F", "G", "H", "L", "N", "T" };
        String[] kota = {
                "BANTEN",
                "JAKARTA",
                "BANDUNG",
                "CIREBON",
                "BOGOR",
                "PEKALONGAN",
                "SEMARANG",
                "SURABAYA",
                "MALANG",
                "TEGAL"
        };

        System.out.print("Masukkan kode plat: ");
        String plat = sc.next(); 

        boolean ditemukan = false;

        for (int i = 0; i < kode.length; i++) {
            if (plat.equalsIgnoreCase(kode[i])) {
                System.out.println("Kota: " + kota[i]);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Kode tidak ditemukan");
        }
    }
}
