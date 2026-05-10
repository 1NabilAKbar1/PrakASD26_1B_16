package P11.Praktikum1;
import java.util.Scanner;
public class SLLMain16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SingleLinkedList16 sll = new SingleLinkedList16();
        System.out.print("Masukkan jumlah mahasiswa yang ingin diinput: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("--- Input Data Mahasiswa ke-" + (i + 1) + " ---");
            System.out.print("NIM   : ");
            String nim = sc.nextLine();
            System.out.print("Nama  : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa16 mhs = new Mahasiswa16(nim, nama, kelas, ipk);
            sll.addLast(mhs);
        }
        sll.print();
    }
}
