package P8.CaseMethod01;
import java.util.Scanner;
public class CMMain16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mahasiswa16 [] mhs = {
            new Mahasiswa16("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa16("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa16("22003", "Citra", "Sistem Informasi Bisnis")
        };
        Buku16[] buku = {
            new Buku16("B001", "Algoritma", 2020),
            new Buku16("B002", "Basis Data", 2019),
            new Buku16("B003", "Pemrograman", 2021),
            new Buku16("B004", "Fisika", 2024)
        };
        Peminjaman16[] pinjam = {
            new Peminjaman16(mhs[0], buku[0], 7),
            new Peminjaman16(mhs[1], buku[1], 3),
            new Peminjaman16(mhs[2], buku[2], 10),
            new Peminjaman16(mhs[2], buku[3], 6),
            new Peminjaman16(mhs[0], buku[1], 4)
        };
        int pilih;
        do {
            System.out.println(" === SISTEM PEMINJAMAN RUANG BACA JTI === ");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.println("Daftar Mahasiswa:");
                    for (int i = 0; i < mhs.length; i++) {
                        mhs[i].tampilMahasiswa();
                    }
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Daftar Buku: ");
                    for (int i = 0; i < buku.length; i++) {
                        buku[i].tampilBuku();
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Data Peminjaman: ");
                    for (int i = 0; i < pinjam.length; i++) {
                        pinjam[i].tampilPeminjaman();
                    }
                    System.out.println();
                    break;
                case 4: 
                    System.out.println("Setelah diurutkan berdasarkan denda terbesar: ");
                    insertionSortDenda(pinjam);
                    for (int i = 0; i < pinjam.length; i++) {
                        pinjam[i].tampilPeminjaman();
                    }
                    System.out.println();
                    break;
                case 5: 
                    System.out.print("Masukkan NIM: ");
                    String cari = sc.nextLine();
                    int hasil = binarySearchNIM(0, pinjam.length - 1, pinjam, cari);
                    if (hasil == -1) {
                        System.out.println("Data tidak ditemukan");
                    } 
                    System.out.println();
                    break;
                default:
                    break;
            }
        } while (pilih != 0);
    }
    static void insertionSortDenda(Peminjaman16[] pinjam) {
        for (int i = 1; i < pinjam.length; i++) {
            Peminjaman16 temp = pinjam[i];
            int j = i -1;
            while (j >= 0 && pinjam[j].denda < temp.denda) {
                pinjam[j + 1] = pinjam[j];
                j--;
            }
            pinjam[j + 1] = temp;
        }
    }
    static int binarySearchNIM(int left, int right, Peminjaman16[] pinjam, String nim) {
        for (int i = 1; i < pinjam.length; i++) {
            Peminjaman16 temp = pinjam[i];
            int j = i - 1;
            while (j >= 0 && Integer.parseInt(pinjam[j].mhs.nim) > Integer.parseInt(temp.mhs.nim)) {
                pinjam[j + 1] = pinjam[j];
                j--;
            }
            pinjam [j + 1] = temp;
        }
        while (left <= right) {
            int mid = (left + right) /2;
            if (pinjam[mid].mhs.nim.equals(nim)) {
                int i = mid;
                while (i >=  0 && pinjam[i].mhs.nim.equals(nim)) {
                    i--;
                }
                i++;
                for (i = mid; i < pinjam.length && pinjam[i].mhs.nim.equals(nim); i++) {
                    pinjam[i].tampilPeminjaman();
                }
                return mid;
            } else if (pinjam[mid].mhs.nim.compareTo(nim) < 0) {
                return binarySearchNIM(mid + 1, right, pinjam, nim);
            } else {
                return binarySearchNIM(left, mid - 1, pinjam, nim);
            }
        }
        return -1;
    }
}
