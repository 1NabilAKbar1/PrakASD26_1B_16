package P13;
import java.util.Scanner;
public class CMMain16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DDLAntrian16 antrian = new DDLAntrian16();
        DDLPesanan16 pesanan = new DDLPesanan16();

        Pembeli16 p1 = new Pembeli16("Andi", "08224500000");
        Pembeli16 p2 = new Pembeli16("Budi", "08224511111");
        Pembeli16 p3 = new Pembeli16("Citra", "08224522222");
        antrian.addLastAntrian(1, p1);
        antrian.addLastAntrian(2, p2);
        antrian.addLastAntrian(3, p3);

        int nomorAntrian = 4;
        int pilih;
        do {
            System.out.println("================================");
            System.out.println(" SISTEM ANTRIAN ROYAL DELISH");
             System.out.println("================================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesanan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");

            pilih = sc.nextInt();
            sc.nextLine();
            switch (pilih) {
                case 1:
                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();
                    System.out.print("No HP : ");
                    String hp = sc.nextLine();
                    Pembeli16 pembeliBaru = new Pembeli16(nama, hp);
                    antrian.addLastAntrian(nomorAntrian, pembeliBaru);
                    System.out.println("Antrian berhasil ditambahkan");
                    System.out.println("Nomor Antrian : " + nomorAntrian);
                    nomorAntrian++;
                    break;
                case 2:
                    antrian.print();
                    break;
                case 3:
                    NodeAntrian16 dipanggil = antrian.removeFirst();
                    if (dipanggil == null) {
                        System.out.println("Antrian kosong");
                    } else {
                        System.out.println("Kode Pesanan : " +dipanggil.nomorAntrian);
                        System.out.println("Nama : " +dipanggil.pembeli.namaPembeli);
                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nama Pesanan : ");
                        String namaPesanan = sc.nextLine();
                        System.out.print("Harga : ");
                        int harga = sc.nextInt();
                        sc.nextLine();
                        Pesanan16 pesanBaru = new Pesanan16(kode, namaPesanan, harga);
                        pesanan.addLastPesanan(pesanBaru);
                        System.out.println("Pesanan berhasil ditambahkan");
                    }
                        break;
                case 4:
                    pesanan.printPesanan();
                    break;
                case 0:
                    System.out.println("Program selesai");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            } 
        } while (pilih != 0);
    }
}

