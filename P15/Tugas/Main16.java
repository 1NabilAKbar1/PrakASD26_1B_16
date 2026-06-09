package P15.Tugas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Main16 {
    static List<Mahasiswa16> listMahasiswa = new ArrayList<>();
    static List<MataKuliah16> listMK = new ArrayList<>();
    static List<Nilai16> listNilai = new ArrayList<>();
    static Queue<Mahasiswa16> queueHapus = new LinkedList<>();

    static void initDataBawaan() {
        listMahasiswa.add(new Mahasiswa16("20001", "Thalhah", "021xxx"));
        listMahasiswa.add(new Mahasiswa16("20002", "Zubair", "021xxx"));
        listMahasiswa.add(new Mahasiswa16("20003", "Abdur-Rahman", "021xxx"));
        listMahasiswa.add(new Mahasiswa16("20004", "Sa'ad", "021xxx"));
        listMahasiswa.add(new Mahasiswa16("20005", "Sa'id", "021xxx"));
        listMahasiswa.add(new Mahasiswa16("20006", "Ubaidah", "021xxx"));

        queueHapus.addAll(listMahasiswa);

        listMK.add(new MataKuliah16("00001", "Internet of Things", 3));
        listMK.add(new MataKuliah16("00002", "Algoritma dan Struktur Data", 2));
        listMK.add(new MataKuliah16("00003", "Algoritma dan Pemrograman", 2));
        listMK.add(new MataKuliah16("00004", "Praktikum Algoritma dan Struktur Data", 3));
        listMK.add(new MataKuliah16("00005", "Praktikum Algoritma dan Pemrograman", 3));
    }

    static void prosesInputNilai(Scanner sc) {
        System.out.println("Masukkan data");
        System.out.print("Kode     : ");
        String kodeNilai = sc.nextLine();
        System.out.print("Nilai    : ");
        double nilaiAngka = sc.nextDouble();
        sc.nextLine();

        System.out.println("\nDAFTAR MAHASISWA");
        System.out.println("************************************************************");
        System.out.printf("%-10s %-20s %-15s\n", "NIM", "Nama", "Telf");
        for (Mahasiswa16 m : listMahasiswa) {
            System.out.printf("%-10s %-20s %-15s\n", m.nim, m.nama, m.noTelp);
        }
        System.out.print("Pilih mahasiswa by nim: ");
        String pilihNim = sc.nextLine();

        System.out.println("\nDAFTAR MATA KULIAH");
        System.out.println("************************************************************");
        System.out.printf("%-10s %-40s %-5s\n", "Kode", "Mata Kuliah", "SKS");
        for (MataKuliah16 mk : listMK) {
            System.out.printf("%-10s %-40s %-5d\n", mk.kode, mk.namaMk, mk.sks);
        }
        System.out.print("Pilih MK by kode: ");
        String pilihKodeMk = sc.nextLine();
        Mahasiswa16 mhsTerpilih = null;
        for (Mahasiswa16 m : listMahasiswa) {
            if (m.nim.equals(pilihNim)) {
                mhsTerpilih = m;
                break;
            }
        }
        MataKuliah16 mkTerpilih = null;
        for (MataKuliah16 mk : listMK) {
            if (mk.kode.equals(pilihKodeMk)) {
                mkTerpilih = mk;
                break;
            }
        }
        if (mhsTerpilih != null && mkTerpilih != null) {
            listNilai.add(new Nilai16(mhsTerpilih, mkTerpilih, nilaiAngka));
            System.out.println("Data nilai transaksi berhasil ditambahkan!");
        } else {
            System.out.println("Gagal Input! Data NIM Mahasiswa atau Kode Mata Kuliah tidak valid.");
        }
    }

    static void prosesTampilNilai() {
        System.out.println("\nDAFTAR NILAI MAHASISWA");
        System.out.println("************************************************************");
        System.out.printf("%-10s %-15s %-40s %-5s %-5s\n", "Nim", "Nama", "Mata Kuliah", "SKS", "Nilai");
        for (Nilai16 n : listNilai) {
            System.out.printf("%-10s %-15s %-40s %-5d %-5.2f\n",
                    n.mhs.nim, n.mhs.nama, n.mk.namaMk, n.mk.sks, n.nilaiAngka);
        }
    }

    static void prosesCariNilai(Scanner sc) {
        prosesTampilNilai();
        System.out.print("Masukkan data mahasiswa [nim] : ");
        String cariNim = sc.nextLine();

        System.out.printf("\n%-10s %-15s %-40s %-5s %-5s\n", "Nim", "Nama", "Mata Kuliah", "SKS", "Nilai");
        int akumulasiSks = 0;
        boolean mhsDitemukan = false;

        for (Nilai16 n : listNilai) {
            if (n.mhs.nim.equals(cariNim)) {
                System.out.printf("%-10s %-15s %-40s %-5d %-5.2f\n", n.mhs.nim, n.mhs.nama, n.mk.namaMk, n.mk.sks,
                        n.nilaiAngka);
                akumulasiSks += n.mk.sks;
                mhsDitemukan = true;
            }
        }
        if (mhsDitemukan) {
            System.out.println("Total SKS " + akumulasiSks + " telah diambil.");
        } else {
            System.out.println("Mahasiswa dengan NIM " + cariNim + " belum memiliki riwayat nilai transaksi.");
        }
    }

    static void prosesUrutNilai() {
        listNilai.sort(Comparator.comparingDouble(nilaiObj -> nilaiObj.nilaiAngka));
        System.out.println("\nDAFTAR NILAI MAHASISWA (TERURUT ASCENDING BY NILAI)");
        prosesTampilNilai();
    }

    static void prosesHapusMahasiswaQueue() {
        if (!queueHapus.isEmpty()) {
            Mahasiswa16 mhsKeluar = queueHapus.poll();
            listMahasiswa.remove(mhsKeluar);
            listNilai.removeIf(transaksi -> transaksi.mhs.nim.equals(mhsKeluar.nim));

            System.out.println("SUKSES: Mahasiswa \"" + mhsKeluar.nama + "\" (NIM: " + mhsKeluar.nim
                    + ") dikeluarkan dari antrean dan datanya dihapus dari sistem.");
        } else {
            System.out.println("Antrean kosong! Tidak ada mahasiswa yang tersisa di dalam Queue.");
        }
    }

    public static void main(String[] args) {
        initDataBawaan();
        Scanner sc = new Scanner(System.in);
        int pilihMenu;

        do {
            System.out.println("************************************************************");
            System.out.println("SISTEM PENGOLAHAN DATA NILAI MAHASISWA SEMESTER");
            System.out.println("************************************************************");
            System.out.println("1. Input Nilai");
            System.out.println("2. Tampil Nilai");
            System.out.println("3. Mencari Nilai Mahasiswa");
            System.out.println("4. Urut Data Nilai");
            System.out.println("5. Hapus Data Mahasiswa Terdepan (Queue)");
            System.out.println("6. Keluar");
            System.out.println("************************************************************");
            System.out.print("Pilih    : ");
            pilihMenu = sc.nextInt();
            sc.nextLine();

            switch (pilihMenu) {
                case 1:
                    prosesInputNilai(sc);
                    break;
                case 2:
                    prosesTampilNilai();
                    break;
                case 3:
                    prosesCariNilai(sc);
                    break;
                case 4:
                    prosesUrutNilai();
                    break;
                case 5:
                    prosesHapusMahasiswaQueue();
                    break;
                case 6:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }
            System.out.println();
        } while (pilihMenu != 6);
    }
}
